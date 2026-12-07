package com.example.luckypay.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.luckypay.dtos.BicicletaClienteDto;
import com.example.luckypay.dtos.BicicletaClienteDtoResponse;
import com.example.luckypay.services.BicicletaClienteServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/bicicletas-cliente")
@RequiredArgsConstructor
public class BicicletaClienteController {

    private final BicicletaClienteServices biciSer;

    // Crear
    @PostMapping("/crear")
    public ResponseEntity<BicicletaClienteDtoResponse> saveBicicleta(
            @Valid @RequestBody BicicletaClienteDto dto) {

        BicicletaClienteDtoResponse bici = biciSer.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(bici);
    }

    // Consulta Bicicleta de Cliente por id
    @GetMapping("/{id}")
    public ResponseEntity<BicicletaClienteDtoResponse> bicicletaId(@PathVariable Long id) {
        return ResponseEntity.ok(biciSer.bicicletaId(id));
    }

    // Consulta Bicicleta de Cliente por id ocultado
    @GetMapping("/bici")
    public ResponseEntity<BicicletaClienteDtoResponse> bicicletaId(
            @RequestBody BicicletaClienteDto dto) {
        return ResponseEntity.ok(biciSer.bicicletaId(dto.getId()));
    }

    // Actualiza Bicicleta de Cliente por el Id
    @PutMapping("/{id}")
    public ResponseEntity<BicicletaClienteDtoResponse> actualizaBicicleta(@PathVariable Long id,
            @Valid @RequestBody BicicletaClienteDto dto) {
        return ResponseEntity.ok(biciSer.bicicletaUpdate(id, dto));
    }

    // Actualiza Bicicleta de Cliente ocultando el Id
    @PutMapping("/bici")
    public ResponseEntity<BicicletaClienteDtoResponse> actualizaBicicleta(
            @Valid @RequestBody BicicletaClienteDto dto) {
        return ResponseEntity.ok(biciSer.bicicletaUpdate(dto.getId(), dto));
    }
}
