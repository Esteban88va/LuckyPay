package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.EmpleadoDto;
import com.example.luckypay.dtos.EmpleadoDtoResponse;
import com.example.luckypay.models.usuarios.Empleado;



@Mapper(componentModel="spring")
public interface EmpleadoMapper {

    @Mapping (source = "nomb",target = "nom")
    @Mapping (source = "apell",target = "ape")
    @Mapping (source = "direc",target = "dir")
    @Mapping (source = "tele",target = "tel")
    @Mapping (source = "numDoc",target = "numDoc")

    @Mapping (target = "cargo",ignore = true )
    @Mapping (target = "tipoDoc", ignore = true)
    Empleado toEntidad(EmpleadoDto empleadoDto );

    @Mapping (source = "nom", target = "nomb")
    @Mapping (source = "ape", target = "apell")
    @Mapping (source = "dir", target = "direc")
    @Mapping (source = "tel", target = "tele")
    @Mapping (source = "tipoDoc.nombre", target = "tipoDoc")
    @Mapping (source = "numDoc", target = "numDoc")

    @Mapping (source = "cargo.cargoEmpl", target = "cargo")
    EmpleadoDtoResponse toDto(Empleado empleado);
}
