package com.example.luckypay.repositoryes;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.luckypay.models.Venta;
import com.example.luckypay.models.usuarios.Cliente;
import com.example.luckypay.models.usuarios.Empleado;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    List<Venta> findByCliente(Cliente cliente);

    List<Venta> findByEmpleado(Empleado empleado);

    List<Venta> findByFechaBetween(
            LocalDateTime desde,
            LocalDateTime hasta);
}
