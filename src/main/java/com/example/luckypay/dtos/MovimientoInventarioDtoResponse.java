package com.example.luckypay.dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoInventarioDtoResponse {

    private Long id;
    private Long idProducto;
    private String nombreProducto;
    private Integer stockActual;
    private String tipoMovimiento;
    private int cantidad;
    private LocalDateTime fecha;
    private String motivo;
}