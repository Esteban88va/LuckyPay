package com.example.luckypay.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.luckypay.dtos.ProductoDto;
import com.example.luckypay.dtos.ProductoDtoResponse;
import com.example.luckypay.models.producto.Producto;




@Mapper (componentModel = "spring")
public interface ProductoMapper {

    //Entidad a DTO
    @Mapping(source ="nom", target = "nomb")
    @Mapping(source ="des", target = "descri")
    @Mapping(source ="precio", target = "precio")
    @Mapping(source ="stock", target = "stock")
    ProductoDtoResponse convierteaDto(Producto producto);

    //Dto a Entidad
    @Mapping (source ="nomb", target = "nom")
    @Mapping (source ="descri", target = "des")
    @Mapping (source ="precio", target = "precio")
    @Mapping (source ="stock", target = "stock")
    Producto convierteaEntidad(ProductoDto productoDto);

}