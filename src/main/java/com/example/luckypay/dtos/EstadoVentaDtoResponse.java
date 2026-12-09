package com.example.luckypay.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstadoVentaDtoResponse {

    private Long idEstadoVenta;
    private String nombre;
    private String descripcion;
    private boolean activo;
}
