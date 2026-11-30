package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.example.luckypay.dtos.AdministradorDto;
import com.example.luckypay.models.usuarios.Administrador;

@Mapper(componentModel = "spring")
public interface AdministradorMapper {

       // De Entidad a DTO
    @Mapping(source = "nom", target = "nomb")
    @Mapping(source = "ape", target = "apell")
    @Mapping(source = "dir", target = "direc")
    @Mapping(source = "tel", target = "tele")
    @Mapping(source = "tipoDoc.id", target = "tipoDoc")   // ← aquí, en vez del ignore
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "password", ignore = true)
    AdministradorDto toDto(Administrador administrador);

    // De DTO a Entidad (el id, activo y tipoDoc los controla el service)
    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "tele", target = "tel")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", ignore = true)
    @Mapping(target = "tipoDoc", ignore = true)
    
    Administrador toEntidad(AdministradorDto dto);

    // Copia los datos del DTO sobre un administrador que ya existe (actualizar)
    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "tele", target = "tel")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", ignore = true)
    @Mapping(target = "tipoDoc", ignore = true)
    @Mapping(target = "ciudad", ignore = true)
    void actualizarEntidad(AdministradorDto dto, @MappingTarget Administrador administrador);
}