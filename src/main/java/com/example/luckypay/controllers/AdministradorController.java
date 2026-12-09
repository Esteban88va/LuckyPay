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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.luckypay.dtos.AdministradorDto;
import com.example.luckypay.dtos.AdministradorDtoResponse;
import com.example.luckypay.services.AdministradorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/administrador")
@RequiredArgsConstructor
public class AdministradorController {

    private final AdministradorService admser;

    // Crear
    @PostMapping("/crear")
    public ResponseEntity<AdministradorDtoResponse> saveAdmin(@Valid @RequestBody AdministradorDto dto) {

        AdministradorDtoResponse admsave = admser.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(admsave);
    }

    // Consulta todos los administradores
    @GetMapping
    public ResponseEntity<List<AdministradorDtoResponse>> todosAdmin() {
        return ResponseEntity.ok(admser.listarTodos());
    }

    // Consultar Administrador por Id por url
    @GetMapping("/{id}")
    public ResponseEntity<AdministradorDtoResponse> admporId(@PathVariable Long id) {
        return ResponseEntity.ok(admser.buscaAdminId(id));
    }

    // Consultar Administrador por Id oculto
    @PostMapping("/buscar")
    public ResponseEntity<AdministradorDtoResponse> admporId2(@RequestBody AdministradorDto dto) {
        return ResponseEntity.ok(admser.buscaAdminId(dto.getId()));
    }

    // Consultar Administrador por Documento
    @GetMapping("/buscar/documento")
    public ResponseEntity<AdministradorDtoResponse> admporDoc(@RequestParam Byte tipoDocId, @RequestParam String numDoc) {
        return ResponseEntity.ok(admser.buscarPorDocumento(tipoDocId, numDoc));
    }

    // Actualizar Administrador
    @PutMapping("/{id}")
    public ResponseEntity<AdministradorDtoResponse> updateAdmin(@PathVariable Long id,
            @Valid @RequestBody AdministradorDto dto) {

        AdministradorDtoResponse adminActualizado = admser.actualizar(id, dto);

        return ResponseEntity.ok(adminActualizado);
    }

    // Eliminar Administrador
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        admser.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}