package com.example.luckypay.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.luckypay.dtos.MovimientoInventarioDto;
import com.example.luckypay.dtos.MovimientoInventarioDtoResponse;
import com.example.luckypay.services.MovimientoInventarioServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/movimientos")
@RequiredArgsConstructor
public class MovimientoInventarioController {

    private final MovimientoInventarioServices movimientoSer;

    // Registrar
    @PostMapping("/crear")
    public ResponseEntity<MovimientoInventarioDtoResponse> saveMovimiento(
            @Valid @RequestBody MovimientoInventarioDto dto) {

        MovimientoInventarioDtoResponse movimiento = movimientoSer.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(movimiento);
    }

    // Consultar los movimientos registrados
    @GetMapping("/listar")
    public ResponseEntity<List<MovimientoInventarioDtoResponse>> listarMovimientos() {
        return ResponseEntity.ok(movimientoSer.listar());
    }

    // Consulta Movimiento por id
    @GetMapping("/{id}")
    public ResponseEntity<MovimientoInventarioDtoResponse> movimientoId(@PathVariable Long id) {
        return ResponseEntity.ok(movimientoSer.movimientoId(id));
    }
}
