package com.example.luckypay.services;

import java.util.List;
import java.util.Optional;

import com.example.luckypay.dtos.VentaDto;
import com.example.luckypay.models.Venta;

public interface VentaService {

    List<Venta> listarVentas();
    Optional<Venta> buscarPorId(Long id);
    Venta guardarVenta(VentaDto ventaDto);
    void eliminarVenta(Long id);
}
