package com.example.luckypay.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.TipoMovimientoDto;
import com.example.luckypay.dtos.TipoMovimientoDtoResponse;
import com.example.luckypay.mappers.TipoMovimientoMapper;
import com.example.luckypay.models.TipoMovimiento;
import com.example.luckypay.repositoryes.TipoMovimientoRepository;
import com.example.luckypay.services.TipoMovimientoServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TipoMovimientoServiceImpl implements TipoMovimientoServices {

    private final TipoMovimientoRepository tipoRepo;
    private final TipoMovimientoMapper tipoMapper;

    // Guardar o crear Tipo de Movimiento
    @Override
    @Transactional
    public TipoMovimientoDtoResponse guardar(TipoMovimientoDto dto) {

        // 1. Validar que no exista un tipo de movimiento con el mismo nombre
        if (tipoRepo.existsByNombreIgnoreCase(dto.getNombre())) {
            throw new IllegalArgumentException(
                    "Ya existe un tipo de movimiento con el nombre: " + dto.getNombre());
        }

        // 2. Convertir DTO en entidad
        TipoMovimiento tipo = tipoMapper.toEntidad(dto);

        // 3. El id es autoincremental y cada tipo nuevo nace activo
        tipo.setId(null);
        tipo.setActivo(true);

        // 4. Guardar tipo de movimiento
        TipoMovimiento tipoGuardado = tipoRepo.save(tipo);

        // 5. Retornar los datos del tipo de movimiento
        return tipoMapper.toDto(tipoGuardado);
    }

    // Consultar solo los tipos de movimiento activos
    @Override
    @Transactional(readOnly = true)
    public List<TipoMovimientoDtoResponse> listarActivos() {
        return tipoRepo.findByActivoTrue()
                .stream()
                .map(tipoMapper::toDto)
                .toList();
    }

    // Tipo de movimiento por Id
    @Override
    @Transactional(readOnly = true)
    public TipoMovimientoDtoResponse tipoId(Long id) {
        return tipoMapper.toDto(buscarEntidad(id));
    }

    // Actualizar datos del Tipo de Movimiento (editar)
    @Override
    @Transactional
    public TipoMovimientoDtoResponse tipoUpdate(Long id, TipoMovimientoDto dto) {
        TipoMovimiento tipoExis = buscarEntidad(id);

        // Si cambió el nombre, validar que el nuevo no esté en uso
        if (!tipoExis.getNombre().equalsIgnoreCase(dto.getNombre())
                && tipoRepo.existsByNombreIgnoreCase(dto.getNombre())) {
            throw new IllegalArgumentException(
                    "Ya existe un tipo de movimiento con el nombre: " + dto.getNombre());
        }

        tipoExis.setNombre(dto.getNombre());
        tipoExis.setDescripcion(dto.getDescripcion());

        TipoMovimiento tipoActualizado = tipoRepo.save(tipoExis);

        return tipoMapper.toDto(tipoActualizado);
    }

    // Activar Tipo de Movimiento
    @Override
    @Transactional
    public TipoMovimientoDtoResponse activar(Long id) {
        return cambiarEstado(id, true);
    }

    // Desactivar Tipo de Movimiento
    @Override
    @Transactional
    public TipoMovimientoDtoResponse desactivar(Long id) {
        return cambiarEstado(id, false);
    }

    // Cambia el estado (activo) de un tipo de movimiento
    private TipoMovimientoDtoResponse cambiarEstado(Long id, boolean estado) {
        TipoMovimiento tipo = buscarEntidad(id);
        tipo.setActivo(estado);
        return tipoMapper.toDto(tipoRepo.save(tipo));
    }

    private TipoMovimiento buscarEntidad(Long id) {
        return tipoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro tipo de movimiento con Id: " + id));
    }
}
