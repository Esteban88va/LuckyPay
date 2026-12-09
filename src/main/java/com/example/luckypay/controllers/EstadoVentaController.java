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

import com.example.luckypay.dtos.EstadoVentaDto;
import com.example.luckypay.dtos.EstadoVentaDtoResponse;
import com.example.luckypay.services.EstadoVentaServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/estados-venta")
@RequiredArgsConstructor
public class EstadoVentaController {

        private final EstadoVentaServices estadoVentaServices;

    // Crear
        @PostMapping
        public ResponseEntity<EstadoVentaDtoResponse> guardar(
        @Valid @RequestBody EstadoVentaDto dto) {

        EstadoVentaDtoResponse estadoGuardado =
                estadoVentaServices.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(estadoGuardado);
}

    // Listar todos
        @GetMapping
        public ResponseEntity<List<EstadoVentaDtoResponse>> listarTodos() {

        return ResponseEntity.ok(
                estadoVentaServices.listarTodos());
}

    // Buscar por ID
        @GetMapping("/{id}")
        public ResponseEntity<EstadoVentaDtoResponse> buscarPorId(
        @PathVariable Long id) {

        return ResponseEntity.ok(
                estadoVentaServices.buscarPorId(id));
}

    // Actualizar
        @PutMapping("/{id}")
        public ResponseEntity<EstadoVentaDtoResponse> actualizar(
        @PathVariable Long id,
        @Valid @RequestBody EstadoVentaDto dto) {

        return ResponseEntity.ok(
                estadoVentaServices.actualizar(id, dto));
}

    // Eliminar
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> eliminar(
        @PathVariable Long id) {

        estadoVentaServices.eliminar(id);
        return ResponseEntity.noContent().build();
}
}
