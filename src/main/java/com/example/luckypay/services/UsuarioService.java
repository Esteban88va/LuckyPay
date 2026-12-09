package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.UsuarioDto;
import com.example.luckypay.dtos.UsuarioDtoResponse;

public interface UsuarioService {

    UsuarioDtoResponse guardar(UsuarioDto usuarioDto);

    // Listar todos los usuarios
    List<UsuarioDtoResponse> listarTodos();

    // Consultar usuario por id
    UsuarioDtoResponse buscarPorId(Long id);

    UsuarioDtoResponse buscarPorNumDoc(String numDoc);

    // Actualizar usuario
    UsuarioDtoResponse actualizar(Long id, UsuarioDto usuarioDto);

    void eliminar(Long id);
}

