package com.mipymes.sistema_contable.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mipymes.sistema_contable.model.MovimientoContable;

@Repository
public interface MovimientoContableRepository extends JpaRepository<MovimientoContable, Long> {
    List<MovimientoContable> findByCuentaId(Long cuentaId);
    List<MovimientoContable> findByAsientoId(Long asientoId);
}
