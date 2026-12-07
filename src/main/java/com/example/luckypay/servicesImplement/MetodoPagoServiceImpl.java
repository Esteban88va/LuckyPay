package com.example.luckypay.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.MetodoPagoDto;
import com.example.luckypay.dtos.MetodoPagoDtoResponse;
import com.example.luckypay.mappers.MetodoPagoMapper;
import com.example.luckypay.models.MetodoPago;
import com.example.luckypay.repositoryes.MetodoPagoRepository;
import com.example.luckypay.services.MetodoPagoServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MetodoPagoServiceImpl implements MetodoPagoServices {

    private final MetodoPagoRepository metodoRepo;
    private final MetodoPagoMapper metodoMapper;

    // Guardar o crear Metodo de Pago
    @Override
    @Transactional
    public MetodoPagoDtoResponse guardar(MetodoPagoDto dto) {

        // 1. Validar que no exista un metodo de pago con el mismo nombre
        if (metodoRepo.existsByNombreIgnoreCase(dto.getNombre())) {
            throw new IllegalArgumentException(
                    "Ya existe un método de pago con el nombre: " + dto.getNombre());
        }

        // 2. Convertir DTO en entidad
        MetodoPago metodo = metodoMapper.toEntidad(dto);

        // 3. El id es autoincremental y cada metodo nuevo nace activo
        metodo.setId(null);
        metodo.setActivo(true);

        // 4. Guardar metodo de pago
        MetodoPago metodoGuardado = metodoRepo.save(metodo);

        // 5. Retornar los datos del metodo de pago
        return metodoMapper.toDto(metodoGuardado);
    }

    // Consultar solo los metodos de pago activos
    @Override
    @Transactional(readOnly = true)
    public List<MetodoPagoDtoResponse> listarActivos() {
        return metodoRepo.findByActivoTrue()
                .stream()
                .map(metodoMapper::toDto)
                .toList();
    }

    // Metodo de servicio por Id
    @Override
    @Transactional(readOnly = true)
    public MetodoPagoDtoResponse metodoId(Long id) {
        return metodoMapper.toDto(buscarEntidad(id));
    }

    // Actualizar datos del Metodo de Pago (editar)
    @Override
    @Transactional
    public MetodoPagoDtoResponse metodoUpdate(Long id, MetodoPagoDto dto) {
        MetodoPago metodoExis = buscarEntidad(id);

        // Si cambió el nombre, validar que el nuevo no esté en uso
        if (!metodoExis.getNombre().equalsIgnoreCase(dto.getNombre())
                && metodoRepo.existsByNombreIgnoreCase(dto.getNombre())) {
            throw new IllegalArgumentException(
                    "Ya existe un método de pago con el nombre: " + dto.getNombre());
        }

        metodoExis.setNombre(dto.getNombre());
        metodoExis.setDescripcion(dto.getDescripcion());

        MetodoPago metodoActualizado = metodoRepo.save(metodoExis);

        return metodoMapper.toDto(metodoActualizado);
    }

    // Activar Metodo de Pago
    @Override
    @Transactional
    public MetodoPagoDtoResponse activar(Long id) {
        return cambiarEstado(id, true);
    }

    // Desactivar Metodo de Pago
    @Override
    @Transactional
    public MetodoPagoDtoResponse desactivar(Long id) {
        return cambiarEstado(id, false);
    }

    // Cambia el estado (activo) de un metodo de pago
    private MetodoPagoDtoResponse cambiarEstado(Long id, boolean estado) {
        MetodoPago metodo = buscarEntidad(id);
        metodo.setActivo(estado);
        return metodoMapper.toDto(metodoRepo.save(metodo));
    }

    private MetodoPago buscarEntidad(Long id) {
        return metodoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro método de pago con Id: " + id));
    }
}
