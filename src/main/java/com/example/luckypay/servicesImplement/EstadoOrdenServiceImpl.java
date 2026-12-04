package com.example.luckypay.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.EstadoOrdenDto;
import com.example.luckypay.dtos.EstadoOrdenDtoResponse;
import com.example.luckypay.mappers.EstadoOrdenMapper;
import com.example.luckypay.models.usuarios.EstadoOrden;
import com.example.luckypay.repositoryes.EstadoOrdenRepository;
import com.example.luckypay.services.EstadoOrdenServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EstadoOrdenServiceImpl implements EstadoOrdenServices {

    private final EstadoOrdenRepository estadoRepo;
    private final EstadoOrdenMapper estadoMapper;

    // Guardar o crear Estado de Orden
    @Override
    @Transactional
    public EstadoOrdenDtoResponse guardar(EstadoOrdenDto dto) {

        // 1. Validar que no exista un estado de orden con el mismo nombre
        if (estadoRepo.existsByNombreIgnoreCase(dto.getNombre())) {
            throw new IllegalArgumentException(
                    "Ya existe un estado de orden con el nombre: " + dto.getNombre());
        }

        // 2. Convertir DTO en entidad
        EstadoOrden estadoOrden = estadoMapper.toEntidad(dto);

        // 3. El id es autoincremental y cada estado nuevo nace activo
        estadoOrden.setId(null);
        estadoOrden.setActivo(true);

        // 4. Guardar estado de orden
        EstadoOrden estadoGuardado = estadoRepo.save(estadoOrden);

        // 5. Retornar los datos del estado de orden
        return estadoMapper.toDto(estadoGuardado);
    }

    // Consultar solo los estados de orden activos
    @Override
    @Transactional(readOnly = true)
    public List<EstadoOrdenDtoResponse> listarActivos() {
        return estadoRepo.findByActivoTrueOrderByOrdenAsc()
                .stream()
                .map(estadoMapper::toDto)
                .toList();
    }

    // Estado de orden por Id
    @Override
    @Transactional(readOnly = true)
    public EstadoOrdenDtoResponse estadoId(Long id) {
        return estadoMapper.toDto(buscarEntidad(id));
    }

    // Actualizar datos del Estado de Orden (editar)
    @Override
    @Transactional
    public EstadoOrdenDtoResponse estadoUpdate(Long id, EstadoOrdenDto dto) {
        EstadoOrden estadoExis = buscarEntidad(id);

        // Si cambió el nombre, validar que el nuevo no esté en uso
        if (!estadoExis.getNombre().equalsIgnoreCase(dto.getNombre())
                && estadoRepo.existsByNombreIgnoreCase(dto.getNombre())) {
            throw new IllegalArgumentException(
                    "Ya existe un estado de orden con el nombre: " + dto.getNombre());
        }

        estadoExis.setNombre(dto.getNombre());
        estadoExis.setDescripcion(dto.getDescripcion());
        estadoExis.setOrden(dto.getOrden());

        EstadoOrden estadoActualizado = estadoRepo.save(estadoExis);

        return estadoMapper.toDto(estadoActualizado);
    }

    // Activar Estado de Orden
    @Override
    @Transactional
    public EstadoOrdenDtoResponse activar(Long id) {
        return cambiarEstado(id, true);
    }

    // Desactivar Estado de Orden
    @Override
    @Transactional
    public EstadoOrdenDtoResponse desactivar(Long id) {
        return cambiarEstado(id, false);
    }

    // Cambia el estado (activo) de un estado de orden
    private EstadoOrdenDtoResponse cambiarEstado(Long id, boolean activo) {
        EstadoOrden estadoOrden = buscarEntidad(id);
        estadoOrden.setActivo(activo);
        return estadoMapper.toDto(estadoRepo.save(estadoOrden));
    }

    private EstadoOrden buscarEntidad(Long id) {
        return estadoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro estado de orden con Id: " + id));
    }
}