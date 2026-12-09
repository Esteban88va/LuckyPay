package com.example.luckypay.mappers;

import com.example.luckypay.dtos.VentaDto;
import com.example.luckypay.dtos.VentaDtoResponse;
import com.example.luckypay.models.Venta;

public interface VentaMapper {

    VentaDtoResponse toDto(Venta venta);

    Venta toEntidad(VentaDto ventaDto);
}
