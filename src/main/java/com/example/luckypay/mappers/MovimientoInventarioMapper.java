package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.MovimientoInventarioDto;
import com.example.luckypay.dtos.MovimientoInventarioDtoResponse;
import com.example.luckypay.models.MovimientoInventario;

@Mapper(componentModel = "spring")
public interface MovimientoInventarioMapper {

    // 1. De DTO a Entidad
    // el id lo genera la base de datos, la fecha y el tipo los pone el service
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "tipoMovimiento", ignore = true)
    MovimientoInventario toEntidad(MovimientoInventarioDto movimientoDto);

    // 2. De Entidad a DTO de respuesta (el tipo sale como su nombre)
    @Mapping(source = "tipoMovimiento.nombre", target = "tipoMovimiento")
    MovimientoInventarioDtoResponse toDto(MovimientoInventario movimiento);
}
