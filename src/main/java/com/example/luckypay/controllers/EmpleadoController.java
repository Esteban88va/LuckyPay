package com.example.luckypay.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.luckypay.dtos.EmpleadoDto;
import com.example.luckypay.dtos.EmpleadoDtoResponse;
import com.example.luckypay.services.EmpleadoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping ("api/Empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService empSer;

    @PostMapping("/crear")
    public ResponseEntity<EmpleadoDtoResponse> saveEmpl(@Valid @RequestBody EmpleadoDto dto) {

        EmpleadoDtoResponse empl = empSer.guardar(dto);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(empl);
    }
    
}
