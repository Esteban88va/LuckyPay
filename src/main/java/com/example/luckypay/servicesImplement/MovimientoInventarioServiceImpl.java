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
import com.example.luckypay.models.producto.Producto;
import com.example.luckypay.repositoryes.MovimientoInventarioRepository;
import com.example.luckypay.repositoryes.ProductoRepository;
import com.example.luckypay.repositoryes.TipoMovimientoRepository;
import com.example.luckypay.services.MovimientoInventarioServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovimientoInventarioServiceImpl implements MovimientoInventarioServices {

    private final MovimientoInventarioRepository movimientoRepo;
    private final ProductoRepository productoRepo;
    private final TipoMovimientoRepository tipoMovimientoRepo;
    private final MovimientoInventarioMapper movimientoMapper;

    @Override
    @Transactional
    public MovimientoInventarioDtoResponse guardar(MovimientoInventarioDto dto) {

        // 1. Buscar producto
        Producto producto = productoRepo.findById(dto.getIdProducto())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro producto con Id: " + dto.getIdProducto()));

        // 2. Buscar tipo de movimiento
        TipoMovimiento tipo = tipoMovimientoRepo.findById(dto.getIdTipoMovimiento())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro tipo de movimiento con Id: " + dto.getIdTipoMovimiento()));

        // 3. Validar que el tipo esté activo
        if (!tipo.isActivo()) {
            throw new IllegalStateException("El tipo de movimiento no está activo");
        }

        // 4. Calcular nuevo stock según el tipo de movimiento
        int stockActual = producto.getStock() != null ? producto.getStock() : 0;
        int cantidad = dto.getCantidad();
        String nombreTipo = tipo.getNombre().trim().toUpperCase();

        int nuevoStock;
        if ("ENTRADA".equals(nombreTipo)) {
            nuevoStock = stockActual + cantidad;
        } else if ("SALIDA".equals(nombreTipo)) {
            if (stockActual < cantidad) {
                throw new IllegalArgumentException(
                        "Stock insuficiente para el producto. Stock actual: " + stockActual);
            }
            nuevoStock = stockActual - cantidad;
        } else if ("AJUSTE".equals(nombreTipo)) {
            nuevoStock = cantidad;
        } else {
            throw new IllegalArgumentException(
                    "Tipo de movimiento no soportado: " + tipo.getNombre());
        }

        producto.setStock(nuevoStock);
        productoRepo.save(producto);

        // 5. Construir y guardar el movimiento
        MovimientoInventario movimiento = movimientoMapper.toEntidad(dto);
        movimiento.setId(null);
        movimiento.setProducto(producto);
        movimiento.setTipoMovimiento(tipo);
        movimiento.setFecha(LocalDateTime.now());

        MovimientoInventario movimientoGuardado = movimientoRepo.save(movimiento);
        return movimientoMapper.toDto(movimientoGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoInventarioDtoResponse> listar() {
        return movimientoRepo.findAll()
                .stream()
                .map(movimientoMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MovimientoInventarioDtoResponse movimientoId(Long id) {
        MovimientoInventario movimiento = movimientoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro movimiento con Id: " + id));
        return movimientoMapper.toDto(movimiento);
    }
}