package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.TipoMovimientoDto;
import com.example.luckypay.dtos.TipoMovimientoDtoResponse;

public interface TipoMovimientoServices {

    TipoMovimientoDtoResponse guardar(TipoMovimientoDto dto);

    List<TipoMovimientoDtoResponse> listarActivos();

    TipoMovimientoDtoResponse tipoId(Long id);

    TipoMovimientoDtoResponse tipoUpdate(Long id, TipoMovimientoDto dto);

    TipoMovimientoDtoResponse activar(Long id);

    TipoMovimientoDtoResponse desactivar(Long id);

}
