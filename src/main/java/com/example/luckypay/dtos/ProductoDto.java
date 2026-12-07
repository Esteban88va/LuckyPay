package com.example.luckypay.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.SuperBuilder;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
@SuperBuilder

public class ProductoDto {
    private Long id;

@JsonProperty("nomb")
@NotBlank(message = "El nombre es obligatorio")
@Size(min = 2, max = 60, message = "El nombre debe tener entre 2 y 60 caracteres")
private String nomb;

@JsonProperty("descri")
@NotBlank(message = "La descripción es obligatoria")
@Size(min = 2, max = 200, message = "La descripción debe tener entre 2 y 200 caracteres")
private String descri;

@JsonProperty ("precio")
@NotNull(message = "El precio es obligatorio")
@Positive(message = "El precio debe ser mayor a 0")
private Double precio;

@JsonProperty ("stock")
@NotNull(message = "El stock es obligatorio")
@PositiveOrZero(message = "El stock no puede ser negativo")
private Integer stock;

}
