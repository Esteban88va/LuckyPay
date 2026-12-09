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

import com.example.luckypay.dtos.VentaDto;
import com.example.luckypay.dtos.VentaDtoResponse;
import com.example.luckypay.services.VentaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/ventas")
@RequiredArgsConstructor
public class VentaController {

    private final VentaService ventaServices;

    @PostMapping("/crear")
    public ResponseEntity<VentaDtoResponse> guardar(
            @Valid @RequestBody VentaDto dto) {

        VentaDtoResponse ventaGuardada =
                ventaServices.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ventaGuardada);
    }

    @GetMapping
    public ResponseEntity<List<VentaDtoResponse>> listarTodos() {

        return ResponseEntity.ok(
                ventaServices.listarVentas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaDtoResponse> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                ventaServices.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VentaDtoResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody VentaDto dto) {

        return ResponseEntity.ok(
                ventaServices.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        ventaServices.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
