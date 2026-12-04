package com.example.luckypay.dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO de respuesta: datos que se devuelven al consultar un movimiento
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoInventarioDtoResponse {

    private Long id;
    private String tipoMovimiento;
    private int cantidad;
    private LocalDateTime fecha;
    private String motivo;
}
