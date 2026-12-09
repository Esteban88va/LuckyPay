package com.example.luckypay.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.DetalleVentaDto;
import com.example.luckypay.dtos.DetalleVentaDtoResponse;
import com.example.luckypay.mappers.DetalleVentaMapper;
import com.example.luckypay.models.DetalleVenta;
import com.example.luckypay.repositoryes.DetalleVentaRepository;
import com.example.luckypay.services.DetalleVentaService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DetalleVentaServicesImpl implements DetalleVentaService {
        private final DetalleVentaRepository detalleVentaRepository;
        private final DetalleVentaMapper detalleVentaMapper;

        @Override
        @Transactional
        public DetalleVentaDto guardar(DetalleVentaDto detalleVentaDto) {

        DetalleVenta detalleVenta =
                detalleVentaMapper.toEntidad(detalleVentaDto);

        detalleVenta.setIdDetalle(null);

        detalleVenta.calcularSubtotal();

        DetalleVenta guardado =
                detalleVentaRepository.save(detalleVenta);

        return detalleVentaDto.toDto(guardado);
        }

        @Override
        @Transactional(readOnly = true)
        public List<DetalleVentaDto> listarTodos() {

        return detalleVentaRepository.findAll()
                .stream()
                .map(detalleVentaMapper::toDto)
                .toList();
        }

        @Override
        @Transactional(readOnly = true)
        public DetalleVentaDto buscarPorId(Long id) {

        DetalleVenta detalleVenta =
                detalleVentaRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Detalle de venta no encontrado con ID: " + id));

        return detalleVentaMapper.toDto(detalleVenta);
        }

        @Override
        @Transactional
        public DetalleVentaDto actualizar(
                Long id,
                DetalleVentaDto detalleVentaDto) {

        DetalleVenta detalleVenta =
                detalleVentaRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Detalle de venta no encontrado con ID: " + id));

        detalleVenta.setCantidad(detalleVentaDto.getCantidad());
        detalleVenta.setPrecioUnitario(
                detalleVentaDto.getPrecioUnitario()
        );

        detalleVenta.calcularSubtotal();

        DetalleVenta actualizado =
                detalleVentaRepository.save(detalleVenta);

        return detalleVentaMapper.toDto(actualizado);
        }

        @Override
        @Transactional
        public void eliminar(Long id) {

        DetalleVenta detalleVenta =
                detalleVentaRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Detalle de venta no encontrado con ID: " + id));

        detalleVentaRepository.delete(detalleVenta);
}

        @Override
        public List<DetalleVentaDtoResponse> listarTodostarTodos() {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'listarTodostarTodos'");
        }
}
