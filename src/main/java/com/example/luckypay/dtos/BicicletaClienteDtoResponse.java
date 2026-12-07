package com.example.luckypay.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO de respuesta: datos que se devuelven al consultar una bicicleta de cliente
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BicicletaClienteDtoResponse {

    private Long id;
    private String marca;
    private String modelo;
    private String color;
}
