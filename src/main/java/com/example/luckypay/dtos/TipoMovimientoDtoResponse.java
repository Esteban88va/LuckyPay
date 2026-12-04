package com.example.luckypay.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO de respuesta: datos que se devuelven al consultar un tipo de movimiento
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoMovimientoDtoResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private boolean activo;
}
