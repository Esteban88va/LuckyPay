package com.example.luckypay.services;


import java.util.List;

import com.example.luckypay.dtos.AdministradorDto;
import com.example.luckypay.dtos.AdministradorDtoResponse;


public interface AdministradorService {

    AdministradorDtoResponse guardar(AdministradorDto administradorDto);

    List<AdministradorDtoResponse> listarTodos();

    AdministradorDtoResponse buscaAdminId(Long id);

    AdministradorDtoResponse actualizar(Long id, AdministradorDto administradorDto);

    AdministradorDtoResponse buscarPorDocumento(Byte tipoDocId, String numDoc);

    void eliminar(Long id);
    
}
