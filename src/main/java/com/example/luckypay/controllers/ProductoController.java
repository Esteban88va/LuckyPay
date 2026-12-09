package com.example.luckypay.controllers;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.luckypay.dtos.ProductoDto;
import com.example.luckypay.dtos.ProductoDtoResponse;
import com.example.luckypay.services.ProductoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController 
@RequestMapping("api/productos")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService productoService;

    // Registrar nuevo producto
    @PostMapping
    public ResponseEntity<ProductoDtoResponse> guardar(@Valid @RequestBody ProductoDto productoDto) {
        ProductoDtoResponse productoGuardado = productoService.guardar(productoDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(productoGuardado);
    }

    //Listar Productos 
    @GetMapping
    public ResponseEntity<List<ProductoDtoResponse>> listarTodos() {
        return ResponseEntity.ok(productoService.listarTodos());
    }
    
    //Consultar Producto por Id
    @GetMapping("/{id}")
    public ResponseEntity<ProductoDtoResponse> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.consultarPorId(id));
    }
    // Consulta producto por id con metodo post
    @PostMapping("/buscar")
    public ResponseEntity<ProductoDtoResponse> consultarPorId(@RequestBody ProductoDto productoDto) {
        ProductoDtoResponse productoEncontrado = productoService.consultarPorId(productoDto.getId());
        return ResponseEntity.ok(productoEncontrado);
    }

    //Acutualizar Producto
    @PutMapping("/{id}")
    public ResponseEntity<ProductoDtoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody ProductoDto productoDto) {
        ProductoDtoResponse productoActualizado = productoService.actualizar(id, productoDto);
        return ResponseEntity.ok(productoActualizado);
    }

    @PutMapping("/actualizar")
   public ResponseEntity<ProductoDtoResponse> actualizar(@Valid @RequestBody ProductoDto productoDto) {
    Long id = productoDto.getId();    
    ProductoDtoResponse productoActualizado = productoService.actualizar(id, productoDto);
        return ResponseEntity.ok(productoActualizado);
    }

    //Eliminar Producto
    @DeleteMapping("/{id}")
    public ResponseEntity <String> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
