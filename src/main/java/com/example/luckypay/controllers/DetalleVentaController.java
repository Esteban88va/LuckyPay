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

import com.example.luckypay.dtos.DetalleVentaDto;
import com.example.luckypay.services.DetalleVentaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/detalles-venta")
@RequiredArgsConstructor
public class DetalleVentaController {

    private final DetalleVentaService detalleVentaServices;

    @PostMapping("/crear")
    public ResponseEntity<DetalleVentaDto> guardar(
            @RequestBody DetalleVentaDto dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(detalleVentaServices.guardar(dto));
    }

    @GetMapping
    public ResponseEntity<List<DetalleVentaDto>> listarTodos() {

        return ResponseEntity.ok(
                detalleVentaServices.listarTodos()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleVentaDto> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                detalleVentaServices.buscarPorId(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleVentaDto> actualizar(
            @PathVariable Long id,
            @RequestBody DetalleVentaDto dto) {

        return ResponseEntity.ok(
                detalleVentaServices.actualizar(id, dto)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        detalleVentaServices.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
