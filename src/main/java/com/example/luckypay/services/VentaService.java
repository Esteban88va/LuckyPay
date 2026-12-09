package com.example.luckypay.services;

import java.util.List;

import com.example.luckypay.dtos.VentaDto;
import com.example.luckypay.dtos.VentaDtoResponse;

public interface VentaService {

    VentaDtoResponse guardar(VentaDto ventaDto);

    List<VentaDtoResponse> listarVentas();

    VentaDtoResponse buscarPorId(Long id);

    VentaDtoResponse actualizar(Long id, VentaDto ventaDto);

    void eliminar(Long id);
}
