package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.UsuarioDto;
import com.example.luckypay.dtos.UsuarioDtoResponse;

public interface UsuarioService {

<<<<<<< HEAD
    // Registrar un nuevo usuario
=======
    // registrar un nuevo usuario
>>>>>>> adb8e96986ad2c0f342bc7f97f3cc41e465a8df0
    UsuarioDtoResponse guardar(UsuarioDto usuarioDto);

    // Listar todos los usuarios
    List<UsuarioDtoResponse> listarTodos();

    // Consultar usuario por id
    UsuarioDtoResponse buscarPorId(Long id);

<<<<<<< HEAD
    // Consultar usuario por numero de documento
=======
    // consultar usuario por numero de documento
>>>>>>> adb8e96986ad2c0f342bc7f97f3cc41e465a8df0
    UsuarioDtoResponse buscarPorNumDoc(String numDoc);

    // Actualizar usuario
    UsuarioDtoResponse actualizar(Long id, UsuarioDto usuarioDto);

<<<<<<< HEAD
    // Eliminar usuario con cuerpo
    void eliminar(Long id);
}
=======
    // Eliminar Usuario
    void eliminar(Long id);

}
>>>>>>> adb8e96986ad2c0f342bc7f97f3cc41e465a8df0
