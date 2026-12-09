package com.example.luckypay.servicesImplement;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.BicicletaClienteDto;
import com.example.luckypay.dtos.BicicletaClienteDtoResponse;
import com.example.luckypay.mappers.BicicletaClienteMapper;
import com.example.luckypay.models.BicicletaCliente;
import com.example.luckypay.repositoryes.BicicletaClienteRepository;
import com.example.luckypay.services.BicicletaClienteServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BicicletaClienteServiceImpl implements BicicletaClienteServices {

    private final BicicletaClienteRepository biciRepo;
    private final BicicletaClienteMapper biciMapper;

    // Guardar o crear Bicicleta de Cliente
    @Override
    @Transactional
    public BicicletaClienteDtoResponse guardar(BicicletaClienteDto dto) {

        // 1. Convertir DTO en entidad
        BicicletaCliente bici = biciMapper.toEntidad(dto);

        // 2. El id es autoincremental
        bici.setId(null);

        // 3. Guardar bicicleta
        BicicletaCliente biciGuardada = biciRepo.save(bici);

        // 4. Retornar los datos de la bicicleta
        return biciMapper.toDto(biciGuardada);
    }

    // Bicicleta de Cliente por Id
    @Override
    @Transactional(readOnly = true)
    public BicicletaClienteDtoResponse bicicletaId(Long id) {
        return biciMapper.toDto(buscarEntidad(id));
    }

    // Actualizar datos de la Bicicleta de Cliente (editar)
    @Override
    @Transactional
    public BicicletaClienteDtoResponse bicicletaUpdate(Long id, BicicletaClienteDto dto) {
        BicicletaCliente biciExis = buscarEntidad(id);

        biciExis.setMarca(dto.getMarca());
        biciExis.setModelo(dto.getModelo());
        biciExis.setColor(dto.getColor());

        BicicletaCliente biciActualizada = biciRepo.save(biciExis);

        return biciMapper.toDto(biciActualizada);
    }

    private BicicletaCliente buscarEntidad(Long id) {
        return biciRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro bicicleta con Id: " + id));
    }
}
