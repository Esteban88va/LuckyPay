package com.example.luckypay.servicesImplement;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.MovimientoInventarioDto;
import com.example.luckypay.dtos.MovimientoInventarioDtoResponse;
import com.example.luckypay.mappers.MovimientoInventarioMapper;
import com.example.luckypay.models.MovimientoInventario;
import com.example.luckypay.models.TipoMovimiento;
import com.example.luckypay.repositoryes.MovimientoInventarioRepository;
import com.example.luckypay.repositoryes.TipoMovimientoRepository;
import com.example.luckypay.services.MovimientoInventarioServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovimientoInventarioServiceImpl implements MovimientoInventarioServices {

    private final MovimientoInventarioRepository movimientoRepo;
    private final TipoMovimientoRepository tipoMovimientoRepo;
    private final MovimientoInventarioMapper movimientoMapper;

    // Registrar Movimiento de Inventario
    @Override
    @Transactional
    public MovimientoInventarioDtoResponse guardar(MovimientoInventarioDto dto) {

        // 1. Buscar el tipo de movimiento
        TipoMovimiento tipo = tipoMovimientoRepo.findById(dto.getIdTipoMovimiento())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro tipo de movimiento con Id: " + dto.getIdTipoMovimiento()));

        // 2. No se pueden registrar movimientos con un tipo desactivado
        if (!tipo.isActivo()) {
            throw new IllegalStateException("El tipo de movimiento no está activo");
        }

        // 3. Convertir DTO en entidad
        MovimientoInventario movimiento = movimientoMapper.toEntidad(dto);

        // 4. El id es autoincremental, la fecha es la del momento y se asigna el tipo
        movimiento.setId(null);
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setTipoMovimiento(tipo);

        // 5. Guardar movimiento
        MovimientoInventario movimientoGuardado = movimientoRepo.save(movimiento);

        // 6. Retornar los datos del movimiento
        return movimientoMapper.toDto(movimientoGuardado);
    }

    // Consultar los movimientos registrados
    @Override
    @Transactional(readOnly = true)
    public List<MovimientoInventarioDtoResponse> listar() {
        return movimientoRepo.findAll()
                .stream()
                .map(movimientoMapper::toDto)
                .toList();
    }

    // Movimiento por Id
    @Override
    @Transactional(readOnly = true)
    public MovimientoInventarioDtoResponse movimientoId(Long id) {
        MovimientoInventario movimiento = movimientoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro movimiento con Id: " + id));
        return movimientoMapper.toDto(movimiento);
    }
}