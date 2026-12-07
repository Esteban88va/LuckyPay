package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.MetodoPagoDto;
import com.example.luckypay.dtos.MetodoPagoDtoResponse;
import com.example.luckypay.models.MetodoPago;

@Mapper(componentModel = "spring")
public interface MetodoPagoMapper {

    // 1. De DTO a Entidad
    // el id lo genera la base de datos y el estado (activo) lo controla el service
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", ignore = true)
    MetodoPago toEntidad(MetodoPagoDto metodoServicioDto);

    // 2. De Entidad a DTO de respuesta
    MetodoPagoDtoResponse toDto(MetodoPago metodoServicio);
}
