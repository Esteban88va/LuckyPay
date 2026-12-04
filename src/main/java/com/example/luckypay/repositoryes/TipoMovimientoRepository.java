package com.example.luckypay.repositoryes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.luckypay.models.TipoMovimiento;

public interface TipoMovimientoRepository extends JpaRepository<TipoMovimiento, Long> {

    // tipo para listar solo los tipos de movimiento activos
    List<TipoMovimiento> findByActivoTrue();

    // tipo para verificar si ya existe un tipo de movimiento con ese nombre
    boolean existsByNombreIgnoreCase(String nombre);
}
