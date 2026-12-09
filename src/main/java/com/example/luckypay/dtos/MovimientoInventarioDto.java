
package com.example.luckypay.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO de entrada: datos que llegan al registrar un movimiento de inventario
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoInventarioDto {
 
    private Long id;
 
    @NotNull(message = "El tipo de movimiento es obligatorio")
    private Long idTipoMovimiento;
 
    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    private Integer cantidad;
 
    @Size(max = 255, message = "El motivo no puede superar los 255 caracteres")
    private String motivo;
}

