package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.ProductoDto;
import com.example.luckypay.dtos.ProductoDtoResponse;



public interface ProductoService {

    //Registrar un producto
    ProductoDtoResponse guardar(ProductoDto productoDto);

    //Listar
    List<ProductoDtoResponse> listarTodos();

    //Consultar producto por Id
    ProductoDtoResponse consultarPorId(Long id);

    // Actualizar producto
    ProductoDtoResponse actualizar(Long id, ProductoDto productoDto);

    // Eliminar producto
    void eliminar(Long id);    
}
