package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.EstadoOrdenDto;
import com.example.luckypay.dtos.EstadoOrdenDtoResponse;

public interface EstadoOrdenServices {

    EstadoOrdenDtoResponse guardar(EstadoOrdenDto dto);

    List<EstadoOrdenDtoResponse> listarActivos();

    EstadoOrdenDtoResponse estadoId(Long id);

    EstadoOrdenDtoResponse estadoUpdate(Long id, EstadoOrdenDto dto);

    EstadoOrdenDtoResponse activar(Long id);

    EstadoOrdenDtoResponse desactivar(Long id);

}