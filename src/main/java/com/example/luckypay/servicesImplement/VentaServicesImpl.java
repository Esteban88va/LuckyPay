package com.example.luckypay.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.VentaDto;
import com.example.luckypay.dtos.VentaDtoResponse;
import com.example.luckypay.mappers.VentaMapper;
import com.example.luckypay.models.Venta;
import com.example.luckypay.repositoryes.VentaRepository;
import com.example.luckypay.services.VentaService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VentaServicesImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final VentaMapper ventaMapper;

    @Override
    @Transactional
    public VentaDtoResponse guardar(VentaDto ventaDto) {

        Venta venta = ventaMapper.toEntidad(ventaDto);

        venta.setIdVenta(null);

        venta.registrar();

        Venta ventaGuardada = ventaRepository.save(venta);

        return ventaMapper.toDto(ventaGuardada);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentaDtoResponse> listarTodos() {

        return ventaRepository.findAll()
                .stream()
                .map(ventaMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VentaDtoResponse buscarPorId(Long id) {

        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro la venta con ID: " + id));

        return ventaMapper.toDto(venta);
    }

    @Override
    @Transactional
    public VentaDtoResponse actualizar(
            Long id,
            VentaDto ventaDto) {

        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro la venta con ID: " + id));

        venta.setFecha(ventaDto.getFecha());
        venta.setTotal(ventaDto.getTotal());
        venta.setEstado(ventaDto.getEstado());

        Venta ventaActualizada = ventaRepository.save(venta);

        return ventaMapper.toDto(ventaActualizada);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {

        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro la venta con ID: " + id));

        ventaRepository.delete(venta);
    }
}
