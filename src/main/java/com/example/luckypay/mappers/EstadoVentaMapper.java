package com.example.luckypay.mappers;

import org.mapstruct.Mapper;

import com.example.luckypay.dtos.EstadoVentaDto;
import com.example.luckypay.dtos.EstadoVentaDtoResponse;
import com.example.luckypay.models.usuarios.EstadoVenta;


@Mapper(componentModel = "spring")
public interface EstadoVentaMapper {

    EstadoVenta toEntidad(EstadoVentaDto dto);

    EstadoVentaDtoResponse toDto(EstadoVenta estadoVenta);
}
