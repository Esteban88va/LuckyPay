package com.example.luckypay.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.SuperBuilder;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@SuperBuilder 
public class ProductoDtoResponse {
    private Long id;

    private String nomb;

    private String descri;

    private Double precio;

    private Integer stock;


}