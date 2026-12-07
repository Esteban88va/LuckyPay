package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.MetodoPagoDto;
import com.example.luckypay.dtos.MetodoPagoDtoResponse;

public interface MetodoPagoServices {

    MetodoPagoDtoResponse guardar(MetodoPagoDto dto);

    List<MetodoPagoDtoResponse> listarActivos();

    MetodoPagoDtoResponse metodoId(Long id);

    MetodoPagoDtoResponse metodoUpdate(Long id, MetodoPagoDto dto);

    MetodoPagoDtoResponse activar(Long id);

    MetodoPagoDtoResponse desactivar(Long id);

}
