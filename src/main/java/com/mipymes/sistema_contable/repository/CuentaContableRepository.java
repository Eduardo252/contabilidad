package com.mipymes.sistema_contable.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mipymes.sistema_contable.model.CuentaContable;
import com.mipymes.sistema_contable.model.TipoCuenta;

@Repository
public interface CuentaContableRepository extends JpaRepository<CuentaContable, Long> {
    Optional<CuentaContable> findByCodigo(String codigo);
    List<CuentaContable> findByTipo(TipoCuenta tipo);
}
