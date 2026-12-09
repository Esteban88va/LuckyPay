package com.example.luckypay.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.luckypay.models.usuarios.EstadoVenta;

public interface EstadoVentaRepository extends JpaRepository<EstadoVenta, Long> {

    boolean existsByNombre(String nombre);
}
