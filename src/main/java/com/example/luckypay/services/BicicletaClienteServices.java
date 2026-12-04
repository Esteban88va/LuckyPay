package com.example.luckypay.services;

import com.example.luckypay.dtos.BicicletaClienteDto;
import com.example.luckypay.dtos.BicicletaClienteDtoResponse;

public interface BicicletaClienteServices {

    BicicletaClienteDtoResponse guardar(BicicletaClienteDto dto);

    BicicletaClienteDtoResponse bicicletaId(Long id);

    BicicletaClienteDtoResponse bicicletaUpdate(Long id, BicicletaClienteDto dto);

}
