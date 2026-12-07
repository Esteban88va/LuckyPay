package com.example.luckypay.mappers;

import com.example.luckypay.dtos.DetalleVentaDto;
import com.example.luckypay.dtos.DetalleVentaDtoResponse;
import com.example.luckypay.models.DetalleVenta;

public interface DetalleVentaMapper {

    DetalleVentaDtoResponse toDto(DetalleVenta detalleVenta);

    DetalleVenta toEntidad(DetalleVentaDto detalleVentaDto);
}