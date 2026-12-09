package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.MovimientoInventarioDto;
import com.example.luckypay.dtos.MovimientoInventarioDtoResponse;

public interface MovimientoInventarioServices {

    MovimientoInventarioDtoResponse guardar(MovimientoInventarioDto dto);

    List<MovimientoInventarioDtoResponse> listar();

    MovimientoInventarioDtoResponse movimientoId(Long id);

}
