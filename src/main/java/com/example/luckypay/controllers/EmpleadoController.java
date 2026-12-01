package com.example.luckypay.controllers;

import java.util.List;
import java.util.Map;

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

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@RequestMapping ("api/Empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService empSer;

    @PostMapping("/crear")
    public ResponseEntity<EmpleadoDtoResponse> saveEmpl(@Valid @RequestBody EmpleadoDto dto) {

        EmpleadoDtoResponse empl = empSer.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(empl);
    }

    @GetMapping("/todos")
    public ResponseEntity<List<EmpleadoDtoResponse>> todosEmple(){
        return ResponseEntity.ok(empSer.listraEmpl());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoDtoResponse> emplId(@PathVariable Long id) {
        return ResponseEntity.ok(empSer.EmplId(id));
    }

    @GetMapping("/empl")
    public ResponseEntity<EmpleadoDtoResponse> EmplId(@RequestParam EmpleadoDto dto) {
        Long id = dto.getId();
        return ResponseEntity.ok(empSer.EmplId(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<EmpleadoDtoResponse> buscarPorDocumento(@RequestParam EmpleadoDto dto) {
        byte tipoDocId = dto.getTipoDoc();
        String numDoc = dto.getNumDoc();
        return ResponseEntity.ok(empSer.buscarPorDocumento(tipoDocId, numDoc));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoDtoResponse> actualizarEmpl(@Valid @PathVariable Long id,
        @RequestBody EmpleadoDto dto) {

        EmpleadoDtoResponse empleActualizado = empSer.Emplupdate(id, dto);

        return ResponseEntity.ok(empleActualizado);
    }

    @PutMapping("/empl")
    public ResponseEntity<EmpleadoDtoResponse> actualizarEmpl(@Valid @PathVariable EmpleadoDto dto) {
        long id = dto.getId();

        EmpleadoDtoResponse empleActualizado = empSer.Emplupdate(id, dto);

        return ResponseEntity.ok(empleActualizado);
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Map<String, String>> eliminarEmpl(@PathVariable("id") Long id) {
        empSer.eliminar(id);
        return ResponseEntity.ok(Map.of("mensaje", "Empleado eliminado correctamente"));
    }
}
