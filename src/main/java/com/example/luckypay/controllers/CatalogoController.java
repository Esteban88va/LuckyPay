package com.example.luckypay.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.luckypay.dtos.CatalogoDto;
import com.example.luckypay.repositoryes.CiudadRepository;
import com.example.luckypay.repositoryes.DepartamentoRepository;
import com.example.luckypay.repositoryes.TipoDocumentoRepository;

import lombok.RequiredArgsConstructor;

// Catálogos de solo lectura que usa el formulario de registro.
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CatalogoController {

    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final DepartamentoRepository departamentoRepository;
    private final CiudadRepository ciudadRepository;

    // GET /api/tipos-documento
    @GetMapping("/tipos-documento")
    public List<CatalogoDto> tiposDocumento() {
        return tipoDocumentoRepository.findAll().stream()
                .map(t -> new CatalogoDto(
                        String.valueOf(t.getId()),
                        t.getNombre(),
                        t.getAbreviatura()))
                .toList();
    }

    // GET /api/departamentos
    @GetMapping("/departamentos")
    public List<CatalogoDto> departamentos() {
        return departamentoRepository.findAll().stream()
                .map(d -> CatalogoDto.of(d.getCodigo(), d.getNombre()))
                .toList();
    }

    // GET /api/ciudades?departamento=05
    @GetMapping("/ciudades")
    public List<CatalogoDto> ciudades(@RequestParam("departamento") String departamento) {
        return ciudadRepository.findByDepartamentoCodigo(departamento).stream()
                .map(c -> CatalogoDto.of(c.getCodigo(), c.getNombre()))
                .toList();
    }
}
