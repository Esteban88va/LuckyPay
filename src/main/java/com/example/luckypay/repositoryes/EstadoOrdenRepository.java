package com.example.luckypay.repositoryes;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.luckypay.models.usuarios.EstadoOrden;

public interface EstadoOrdenRepository extends JpaRepository<EstadoOrden, Long> {

    // De Esteban: lo usa OrdenServicio, no se toca
    Optional<EstadoOrden> findByNombre(String nombre);

    // Consulta para listar solo los estados de orden activos, segun su posicion en el flujo
    List<EstadoOrden> findByActivoTrueOrderByOrdenAsc();

    // Consulta para verificar si ya existe un estado de orden con ese nombre
    boolean existsByNombreIgnoreCase(String nombre);
}