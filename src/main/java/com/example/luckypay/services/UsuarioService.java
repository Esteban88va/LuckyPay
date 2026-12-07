package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.UsuarioDto;
import com.example.luckypay.dtos.UsuarioDtoResponse;

public interface UsuarioService {

    // Registrar un nuevo usuario
    UsuarioDtoResponse guardar(UsuarioDto usuarioDto);

    // Listar todos los usuarios
    List<UsuarioDtoResponse> listarTodos();

    // Consultar usuario por id
    UsuarioDtoResponse buscarPorId(Long id);

    // Consultar usuario por numero de documento
    UsuarioDtoResponse buscarPorNumDoc(String numDoc);

    // Actualizar usuario
    UsuarioDtoResponse actualizar(Long id, UsuarioDto usuarioDto);

    // Eliminar usuario con cuerpo
    void eliminar(Long id);
}
