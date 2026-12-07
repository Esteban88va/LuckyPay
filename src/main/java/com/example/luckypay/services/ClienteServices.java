package com.example.luckypay.services;


import java.util.List;

import com.example.luckypay.dtos.ClienteDto;
import com.example.luckypay.dtos.ClienteDtoResponse;



public interface ClienteServices {

    ClienteDtoResponse guardar(ClienteDto clienteDto);

    List<ClienteDtoResponse> listarTodos();

    ClienteDtoResponse buscaCliId(Long id);

    ClienteDtoResponse actualizar(Long id, ClienteDto clienteDto);

    ClienteDtoResponse buscarPorDocumento(Byte tipoDocId, String numDoc);

    void eliminar(Long id);

}
