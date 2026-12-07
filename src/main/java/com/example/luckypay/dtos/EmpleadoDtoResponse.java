package com.example.luckypay.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class EmpleadoDtoResponse extends UsuarioDtoResponse{

    private Byte cargo;
    private Double sueldo;

}
