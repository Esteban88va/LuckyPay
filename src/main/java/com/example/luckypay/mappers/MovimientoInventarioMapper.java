package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.MovimientoInventarioDto;
import com.example.luckypay.dtos.MovimientoInventarioDtoResponse;
import com.example.luckypay.models.MovimientoInventario;

@Mapper(componentModel = "spring")
public interface MovimientoInventarioMapper {

    // 1. De DTO a Entidad
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "producto", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "tipoMovimiento", ignore = true)
    MovimientoInventario toEntidad(MovimientoInventarioDto movimientoDto);

    // 2. De Entidad a DTO de respuesta
    @Mapping(source = "producto.id", target = "idProducto")
    @Mapping(source = "producto.nom", target = "nombreProducto")
    @Mapping(source = "producto.stock", target = "stockActual")
    @Mapping(source = "tipoMovimiento.nombre", target = "tipoMovimiento")
    MovimientoInventarioDtoResponse toDto(MovimientoInventario movimiento);
}