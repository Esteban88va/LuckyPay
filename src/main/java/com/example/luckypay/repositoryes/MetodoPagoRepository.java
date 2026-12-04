package com.example.luckypay.repositoryes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.luckypay.models.MetodoPago;

public interface MetodoPagoRepository extends JpaRepository<MetodoPago, Long> {

    // metodo para listar solo los metodos de pago activos
    List<MetodoPago> findByActivoTrue();

    // metodo para verificar si ya existe un metodo de pago con ese nombre
    boolean existsByNombreIgnoreCase(String nombre);
}
