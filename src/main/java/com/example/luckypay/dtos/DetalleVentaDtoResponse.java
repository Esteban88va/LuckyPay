package com.example.luckypay.dtos;

import java.math.BigDecimal;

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
public class DetalleVentaDtoResponse {

    private Long idDetalle;

    private int cantidad;

    private BigDecimal precioUnitario;

    private BigDecimal subtotal;

    private Long ventaId;
}