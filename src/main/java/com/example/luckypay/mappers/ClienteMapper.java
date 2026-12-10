package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.ClienteDto;
import com.example.luckypay.dtos.ClienteDtoResponse;
import com.example.luckypay.models.usuarios.Cliente;



@Mapper(componentModel = "spring")
public interface ClienteMapper {

    // Entidad -> DTO de respuesta
    @Mapping(source = "nom", target = "nomb")
    @Mapping(source = "ape", target = "apell")
    @Mapping(source = "dir", target = "direc")
    @Mapping(source = "tel", target = "tele")
    @Mapping(source = "tipoDoc.nombre", target = "tipoDoc")
    @Mapping(source = "ciudad.nombre", target = "ciudad")
    @Mapping(source = "ciudad.departamento.nombre", target = "departamento")
    @Mapping(source = "tipoCliente.nom_TipoCli", target = "tipCli")
    ClienteDtoResponse toDto(Cliente cliente);

    // DTO -> Entidad
    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "tele", target = "tel")
    @Mapping(target = "tipoDoc", ignore = true)
    @Mapping(target = "ciudad", ignore = true)
    @Mapping(target = "tipoCliente", ignore = true)
    @Mapping(target = "id", ignore = true)
    Cliente toEntidad(ClienteDto clienteDto);
}