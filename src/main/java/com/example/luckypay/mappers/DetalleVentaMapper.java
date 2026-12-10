package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.DetalleVentaDto;
import com.example.luckypay.models.DetalleVenta;

@Mapper(componentModel = "spring")
public interface DetalleVentaMapper {

    // Entidad -> DTO
    @Mapping(source = "venta.idVenta", target = "ventaId")
    DetalleVentaDto toDto(DetalleVenta detalleVenta);

    // DTO -> Entidad
    @Mapping(source = "ventaId", target = "venta.idVenta")
    DetalleVenta toEntidad(DetalleVentaDto detalleVentaDto);
}