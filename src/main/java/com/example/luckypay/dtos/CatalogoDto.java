package com.example.luckypay.dtos;

public record CatalogoDto(String codigo, String nombre, String abreviatura) {

    public static CatalogoDto of(String codigo, String nombre) {
        return new CatalogoDto(codigo, nombre, null);
    }
}
