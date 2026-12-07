package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.EmpleadoDto;
import com.example.luckypay.dtos.EmpleadoDtoResponse;
import com.example.luckypay.models.usuarios.Empleado;


@Mapper(componentModel = "spring")
public interface EmpleadoMapper {

    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "tele", target = "tel")
    @Mapping(source = "numDoc", target = "numDoc")
    @Mapping(target = "cargo", ignore = true)
    @Mapping(target = "tipoDoc", ignore = true)
    @Mapping(target = "ciudad", ignore = true)
    Empleado toEntidad(EmpleadoDto empleadoDto);

    @Mapping(source = "nom", target = "nomb")
    @Mapping(source = "ape", target = "apell")
    @Mapping(source = "dir", target = "direc")
    @Mapping(source = "tel", target = "tele")
    @Mapping(source = "numDoc", target = "numDoc")
    @Mapping(source = "tipoDoc.nombre", target = "tipoDoc")
    @Mapping(source = "cargo.cargoEmpl", target = "cargo")
    @Mapping(source = "ciudad.nombre", target = "ciudad") // ajusta al campo de Ciudad (ej. nombre o codigo)
    @Mapping(target = "departamento", ignore = true) // o source = "ciudad.departamento.nombre" si aplica
    EmpleadoDtoResponse toDto(Empleado empleado);
}