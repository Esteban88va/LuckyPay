package com.example.luckypay.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO de entrada: datos que llegan al crear o editar una bicicleta de cliente
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BicicletaClienteDto {

    private Long id;

    @NotBlank(message = "La marca es obligatoria")
    @Size(max = 50, message = "La marca no puede superar los 50 caracteres")
    private String marca;

    @NotBlank(message = "El modelo es obligatorio")
    @Size(max = 50, message = "El modelo no puede superar los 50 caracteres")
    private String modelo;

    @Size(max = 30, message = "El color no puede superar los 30 caracteres")
    private String color;
}
