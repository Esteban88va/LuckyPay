package com.example.luckypay.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.luckypay.dtos.EstadoOrdenDto;
import com.example.luckypay.dtos.EstadoOrdenDtoResponse;
import com.example.luckypay.services.EstadoOrdenServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/estados-orden")
@RequiredArgsConstructor
public class EstadoOrdenController {

    private final EstadoOrdenServices estadoSer;

    // Crear
    @PostMapping("/crear")
    public ResponseEntity<EstadoOrdenDtoResponse> saveEstado(@Valid @RequestBody EstadoOrdenDto dto) {

        EstadoOrdenDtoResponse estado = estadoSer.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(estado);
    }

    // Consultar los estados de orden activos
    @GetMapping("/activos")
    public ResponseEntity<List<EstadoOrdenDtoResponse>> activosEstado() {
        return ResponseEntity.ok(estadoSer.listarActivos());
    }

    // Consulta Estado de Orden por id
    @GetMapping("/{id}")
    public ResponseEntity<EstadoOrdenDtoResponse> estadoId(@PathVariable Long id) {
        return ResponseEntity.ok(estadoSer.estadoId(id));
    }

    // Consulta Estado de Orden por id ocultado
    @GetMapping("/estado")
    public ResponseEntity<EstadoOrdenDtoResponse> estadoId(@RequestBody EstadoOrdenDto dto) {
        return ResponseEntity.ok(estadoSer.estadoId(dto.getId()));
    }

    // Actualiza Estado de Orden por el Id
    @PutMapping("/{id}")
    public ResponseEntity<EstadoOrdenDtoResponse> actualizaEstado(@PathVariable Long id,
            @Valid @RequestBody EstadoOrdenDto dto) {
        return ResponseEntity.ok(estadoSer.estadoUpdate(id, dto));
    }

    // Actualiza Estado de Orden ocultando el Id
    @PutMapping("/estado")
    public ResponseEntity<EstadoOrdenDtoResponse> actualizaEstado(@Valid @RequestBody EstadoOrdenDto dto) {
        return ResponseEntity.ok(estadoSer.estadoUpdate(dto.getId(), dto));
    }

    // Activar Estado de Orden
    @PutMapping("/{id}/activar")
    public ResponseEntity<EstadoOrdenDtoResponse> activarEstado(@PathVariable Long id) {
        return ResponseEntity.ok(estadoSer.activar(id));
    }

    // Desactivar Estado de Orden
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<EstadoOrdenDtoResponse> desactivarEstado(@PathVariable Long id) {
        return ResponseEntity.ok(estadoSer.desactivar(id));
    }
}
