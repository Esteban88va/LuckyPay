package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.UsuarioDto;
import com.example.luckypay.dtos.UsuarioDtoResponse;

public interface UsuarioService {

    // registrar un nuevo usuario
    UsuarioDtoResponse guardar(UsuarioDto usuarioDto);

    List<UsuarioDtoResponse> listarTodos();

    UsuarioDtoResponse buscarPorId(Long id);

    UsuarioDtoResponse buscarPorNumDoc(String numDoc);

    UsuarioDtoResponse  actualizar(Long id, UsuarioDto usuarioDto);

    void eliminar(Long id);

}

