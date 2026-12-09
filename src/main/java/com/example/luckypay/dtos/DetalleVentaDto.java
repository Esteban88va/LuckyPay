package com.example.luckypay.dtos;

import java.math.BigDecimal;

import com.example.luckypay.models.DetalleVenta;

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
public class DetalleVentaDto {

    private Long idDetalle;

    private int cantidad;

    private BigDecimal precioUnitario;

    private BigDecimal subtotal;

    private Long ventaId;

    public DetalleVentaDto toDto(DetalleVenta guardado) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toDto'");
    }
}
