package com.example.luckypay.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.EstadoVentaDto;
import com.example.luckypay.dtos.EstadoVentaDtoResponse;
import com.example.luckypay.exceptions.RecursoDuplicadoException;
import com.example.luckypay.exceptions.RecursoNoEncontradoException;
import com.example.luckypay.mappers.EstadoVentaMapper;
import com.example.luckypay.models.usuarios.EstadoVenta;
import com.example.luckypay.repositoryes.EstadoVentaRepository;
import com.example.luckypay.services.EstadoVentaServices;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EstadoVentaServicesImpl implements EstadoVentaServices {

    private final EstadoVentaRepository estadoVentaRepository;
    private final EstadoVentaMapper estadoVentaMapper;

    // Crear
    @Override
    @Transactional
    public EstadoVentaDtoResponse guardar(EstadoVentaDto dto) {

        if (estadoVentaRepository.existsByNombre(dto.getNombre())) {
            throw new RecursoDuplicadoException(
                    "El estado de venta ya se encuentra registrado");
        }

        EstadoVenta estadoVenta = estadoVentaMapper.toEntidad(dto);

        estadoVenta.setIdEstadoVenta(null);

        EstadoVenta estadoGuardado = estadoVentaRepository.save(estadoVenta);

        return estadoVentaMapper.toDto(estadoGuardado);
    }

    // Listar todos
    @Override
    @Transactional
    public List<EstadoVentaDtoResponse> listarTodos() {

        return estadoVentaRepository.findAll()
                .stream()
                .map(estadoVentaMapper::toDto)
                .toList();
    }

    // Buscar por ID
    @Override
    @Transactional
    public EstadoVentaDtoResponse buscarPorId(Long id) {

        EstadoVenta estadoVenta = estadoVentaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Estado de venta no encontrado con ID: " + id));

        return estadoVentaMapper.toDto(estadoVenta);
    }

    // Actualizar
    @Override
    @Transactional
    public EstadoVentaDtoResponse actualizar(Long id, EstadoVentaDto dto) {

        EstadoVenta estadoVenta = estadoVentaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Estado de venta no encontrado con ID: " + id));

        estadoVenta.setNombre(dto.getNombre());
        estadoVenta.setDescripcion(dto.getDescripcion());
        estadoVenta.setActivo(dto.isActivo());

        EstadoVenta actualizado = estadoVentaRepository.save(estadoVenta);

        return estadoVentaMapper.toDto(actualizado);
    }

    // Eliminar
    @Override
    @Transactional
    public void eliminar(Long id) {

        EstadoVenta estadoVenta = estadoVentaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Estado de venta no encontrado con ID: " + id));

        estadoVentaRepository.delete(estadoVenta);
    }
}