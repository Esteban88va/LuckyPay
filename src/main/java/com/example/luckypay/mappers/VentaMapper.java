package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.VentaDto;
import com.example.luckypay.dtos.VentaDtoResponse;
import com.example.luckypay.models.Venta;

@Mapper(componentModel = "spring")
public interface VentaMapper {

    // Entidad -> DTO de respuesta
    @Mapping(source = "cliente.id", target = "clienteId")
    @Mapping(source = "empleado.id", target = "empleadoId")
    VentaDtoResponse toDto(Venta venta);

    // DTO -> Entidad
    @Mapping(source = "clienteId", target = "cliente.id")
    @Mapping(source = "empleadoId", target = "empleado.id")
    Venta toEntidad(VentaDto ventaDto);
}
