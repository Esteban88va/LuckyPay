package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.TipoMovimientoDto;
import com.example.luckypay.dtos.TipoMovimientoDtoResponse;
import com.example.luckypay.models.TipoMovimiento;

@Mapper(componentModel = "spring")
public interface TipoMovimientoMapper {

    // 1. De DTO a Entidad
    // el id lo genera la base de datos y el estado (activo) lo controla el service
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", ignore = true)
    TipoMovimiento toEntidad(TipoMovimientoDto tipoMovimientoDto);

    // 2. De Entidad a DTO de respuesta
    TipoMovimientoDtoResponse toDto(TipoMovimiento tipoMovimiento);
}
