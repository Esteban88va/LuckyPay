package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.EstadoOrdenDto;
import com.example.luckypay.dtos.EstadoOrdenDtoResponse;
import com.example.luckypay.models.usuarios.EstadoOrden;

@Mapper(componentModel = "spring")
public interface EstadoOrdenMapper {

    // 1. De DTO a Entidad
    // el id lo genera la base de datos y el estado (activo) lo controla el service
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", ignore = true)
    EstadoOrden toEntidad(EstadoOrdenDto estadoOrdenDto);

    // 2. De Entidad a DTO de respuesta
    EstadoOrdenDtoResponse toDto(EstadoOrden estadoOrden);
}