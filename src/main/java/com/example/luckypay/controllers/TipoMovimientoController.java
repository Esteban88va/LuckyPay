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

import com.example.luckypay.dtos.TipoMovimientoDto;
import com.example.luckypay.dtos.TipoMovimientoDtoResponse;
import com.example.luckypay.services.TipoMovimientoServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/tipos-movimiento")
@RequiredArgsConstructor
public class TipoMovimientoController {

    private final TipoMovimientoServices tipoSer;

    // Crear
    @PostMapping("/crear")
    public ResponseEntity<TipoMovimientoDtoResponse> saveTipo(@Valid @RequestBody TipoMovimientoDto dto) {

        TipoMovimientoDtoResponse tipo = tipoSer.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(tipo);
    }

    // Consultar los tipos de movimiento activos
    @GetMapping("/activos")
    public ResponseEntity<List<TipoMovimientoDtoResponse>> activosTipo() {
        return ResponseEntity.ok(tipoSer.listarActivos());
    }

    // Consulta Tipo de Movimiento por id
    @GetMapping("/{id}")
    public ResponseEntity<TipoMovimientoDtoResponse> tipoId(@PathVariable Long id) {
        return ResponseEntity.ok(tipoSer.tipoId(id));
    }

    // Consulta Tipo de Movimiento por id ocultado
    @GetMapping("/tipo")
    public ResponseEntity<TipoMovimientoDtoResponse> tipoId(@RequestBody TipoMovimientoDto dto) {
        return ResponseEntity.ok(tipoSer.tipoId(dto.getId()));
    }

    // Actualiza Tipo de Movimiento por el Id
    @PutMapping("/{id}")
    public ResponseEntity<TipoMovimientoDtoResponse> actualizaTipo(@PathVariable Long id,
            @Valid @RequestBody TipoMovimientoDto dto) {
        return ResponseEntity.ok(tipoSer.tipoUpdate(id, dto));
    }

    // Actualiza Tipo de Movimiento ocultando el Id
    @PutMapping("/tipo")
    public ResponseEntity<TipoMovimientoDtoResponse> actualizaTipo(@Valid @RequestBody TipoMovimientoDto dto) {
        return ResponseEntity.ok(tipoSer.tipoUpdate(dto.getId(), dto));
    }

    // Activar Tipo de Movimiento
    @PutMapping("/{id}/activar")
    public ResponseEntity<TipoMovimientoDtoResponse> activarTipo(@PathVariable Long id) {
        return ResponseEntity.ok(tipoSer.activar(id));
    }

    // Desactivar Tipo de Movimiento
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<TipoMovimientoDtoResponse> desactivarTipo(@PathVariable Long id) {
        return ResponseEntity.ok(tipoSer.desactivar(id));
    }
}
