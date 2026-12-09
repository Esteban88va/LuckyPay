package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.EstadoVentaDto;
import com.example.luckypay.dtos.EstadoVentaDtoResponse;

public interface EstadoVentaServices {

    EstadoVentaDtoResponse guardar(EstadoVentaDto dto);

    List<EstadoVentaDtoResponse> listarTodos();

    EstadoVentaDtoResponse buscarPorId(Long id);

    EstadoVentaDtoResponse actualizar(Long id, EstadoVentaDto dto);

    void eliminar(Long id);
}

