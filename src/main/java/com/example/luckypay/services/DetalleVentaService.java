package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.DetalleVentaDto;


public interface DetalleVentaService {

    DetalleVentaDto guardar(DetalleVentaDto detalleVentaDto);

    List<DetalleVentaDto> listarTodos();

    DetalleVentaDto buscarPorId(Long id);

    DetalleVentaDto actualizar(Long id, DetalleVentaDto detalleVentaDto);

    void eliminar(Long id);
}
