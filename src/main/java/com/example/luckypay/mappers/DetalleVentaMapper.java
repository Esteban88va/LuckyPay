package com.example.luckypay.mappers;

import com.example.luckypay.dtos.DetalleVentaDto;
import com.example.luckypay.models.DetalleVenta;

public interface DetalleVentaMapper {

    DetalleVentaDto toDto(DetalleVenta detalleVenta);

    DetalleVenta toEntidad(DetalleVentaDto detalleVentaDto);
}