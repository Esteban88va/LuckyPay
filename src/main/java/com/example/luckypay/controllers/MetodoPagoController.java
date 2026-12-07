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

import com.example.luckypay.dtos.MetodoPagoDto;
import com.example.luckypay.dtos.MetodoPagoDtoResponse;
import com.example.luckypay.services.MetodoPagoServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/metodos-pago")
@RequiredArgsConstructor
public class MetodoPagoController {

    private final MetodoPagoServices metodoSer;

    // Crear
    @PostMapping("/crear")
    public ResponseEntity<MetodoPagoDtoResponse> saveMetodo(@Valid @RequestBody MetodoPagoDto dto) {

        MetodoPagoDtoResponse metodo = metodoSer.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(metodo);
    }

    // Consultar los metodos de pago activos
    @GetMapping("/activos")
    public ResponseEntity<List<MetodoPagoDtoResponse>> activosMetodo() {
        return ResponseEntity.ok(metodoSer.listarActivos());
    }

    // Consulta Metodo de Pago por id
    @GetMapping("/{id}")
    public ResponseEntity<MetodoPagoDtoResponse> metodoId(@PathVariable Long id) {
        return ResponseEntity.ok(metodoSer.metodoId(id));
    }

    // Consulta Metodo de Pago por id ocultado
    @GetMapping("/metodo")
    public ResponseEntity<MetodoPagoDtoResponse> metodoId(@RequestBody MetodoPagoDto dto) {
        return ResponseEntity.ok(metodoSer.metodoId(dto.getId()));
    }

    // Actualiza Metodo de Pago por el Id
    @PutMapping("/{id}")
    public ResponseEntity<MetodoPagoDtoResponse> actualizaMetodo(@PathVariable Long id,
            @Valid @RequestBody MetodoPagoDto dto) {
        return ResponseEntity.ok(metodoSer.metodoUpdate(id, dto));
    }

    // Actualiza Metodo de Pago ocultando el Id
    @PutMapping("/metodo")
    public ResponseEntity<MetodoPagoDtoResponse> actualizaMetodo(@Valid @RequestBody MetodoPagoDto dto) {
        return ResponseEntity.ok(metodoSer.metodoUpdate(dto.getId(), dto));
    }

    // Activar Metodo de Pago
    @PutMapping("/{id}/activar")
    public ResponseEntity<MetodoPagoDtoResponse> activarMetodo(@PathVariable Long id) {
        return ResponseEntity.ok(metodoSer.activar(id));
    }

    // Desactivar Metodo de Pago
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<MetodoPagoDtoResponse> desactivarMetodo(@PathVariable Long id) {
        return ResponseEntity.ok(metodoSer.desactivar(id));
    }
}
