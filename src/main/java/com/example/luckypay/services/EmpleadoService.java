package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.EmpleadoDto;
import com.example.luckypay.dtos.EmpleadoDtoResponse;

public interface EmpleadoService {

    EmpleadoDtoResponse guardar(EmpleadoDto dto);

    List<EmpleadoDtoResponse> listraEmpl();

    EmpleadoDtoResponse EmplId(long id);

    EmpleadoDtoResponse buscarPorDocumento(Byte tipoDocId,String numDoc);

    EmpleadoDtoResponse Emplupdate (Long id, EmpleadoDto dto);

    void eliminar(Long id);
}
