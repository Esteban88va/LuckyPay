package com.example.luckypay.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class VentaDtoResponse {

    private Long idVenta;

    private LocalDateTime fecha;

    private BigDecimal total;

    private String estado;

    private Long clienteId;

    private Long empleadoId;
}
