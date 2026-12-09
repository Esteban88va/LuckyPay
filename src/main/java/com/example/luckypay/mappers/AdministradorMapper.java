package com.example.luckypay.mappers;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.AdministradorDto;
import com.example.luckypay.dtos.AdministradorDtoResponse;
import com.example.luckypay.models.usuarios.Administrador;



@Mapper(componentModel = "spring")
public interface AdministradorMapper {

    // Entidad -> DTO de respuesta
    @Mapping(source = "nom", target = "nomb")
    @Mapping(source = "ape", target = "apell")
    @Mapping(source = "dir", target = "direc")
    @Mapping(source = "tel", target = "tele")
    @Mapping(source = "tipoDoc.nombre", target = "tipoDoc")
    @Mapping(source = "tipoDoc.nombre", target = "nomTipoDoc")
    @Mapping(source = "ciudad.nombre", target = "ciudad")
    @Mapping(source = "telefonoCorporativo", target = "telefonoCorporativo")
    @Mapping(source = "ciudad.departamento.nombre", target = "departamento")
    AdministradorDtoResponse toDto(Administrador administrador);

    // DTO -> Entidad
    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "tele", target = "tel")
    @Mapping(target = "tipoDoc", ignore = true)
    @Mapping(target = "ciudad", ignore = true)
    @Mapping(target = "id", ignore = true)
    Administrador toEntidad(AdministradorDto administradorDto);
}