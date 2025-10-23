package com.mipymes.sistema_contable.service;

import org.springframework.stereotype.Service;

import com.mipymes.sistema_contable.model.TipoCuenta;
import com.mipymes.sistema_contable.repository.CuentaContableRepository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DataInitializer {
    private final CuentaContableRepository cuentaRepository;
    
    @PostConstruct
    public void init() {
        // Solo verificar que tenemos datos, no insertar porque ya están en la BD
        long count = cuentaRepository.count();
        System.out.println(" Cuentas contables encontradas: " + count);
        
        if (count == 0) {
            System.out.println(" No se encontraron cuentas contables en la base de datos");
            System.out.println(" Ejecuta el script SQL primero en MySQL Workbench");
        } else {
            System.out.println(" Base de datos cargada correctamente");
            
            // Mostrar resumen de cuentas por tipo
            System.out.println("\n Resumen de cuentas:");
            for (TipoCuenta tipo : TipoCuenta.values()) {
                long cantidad = cuentaRepository.findByTipo(tipo).size();
                System.out.println("   " + tipo + ": " + cantidad + " cuentas");
            }
        }
    }
}

