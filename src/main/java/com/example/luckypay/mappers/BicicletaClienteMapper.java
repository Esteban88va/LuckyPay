package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.BicicletaClienteDto;
import com.example.luckypay.dtos.BicicletaClienteDtoResponse;
import com.example.luckypay.models.BicicletaCliente;

@Mapper(componentModel = "spring")
public interface BicicletaClienteMapper {

    // 1. De DTO a Entidad
    // el id lo genera la base de datos
    @Mapping(target = "id", ignore = true)
    BicicletaCliente toEntidad(BicicletaClienteDto bicicletaClienteDto);

    // 2. De Entidad a DTO de respuesta
    BicicletaClienteDtoResponse toDto(BicicletaCliente bicicletaCliente);
}
