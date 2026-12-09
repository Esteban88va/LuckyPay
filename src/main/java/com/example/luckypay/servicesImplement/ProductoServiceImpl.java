package com.example.luckypay.servicesImplement;


import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.ProductoDto;
import com.example.luckypay.dtos.ProductoDtoResponse;
import com.example.luckypay.mappers.ProductoMapper;
import com.example.luckypay.models.producto.Producto;
import com.example.luckypay.repositoryes.ProductoRepository;
import com.example.luckypay.services.ProductoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;


    @Override 
    @Transactional 

    //Registrar Producto
    public ProductoDtoResponse guardar(ProductoDto productoDto) {
        
        // Validar que el producto no exista en la base de datos
        Producto productoExistente = productoRepository.findByNom(productoDto.getNomb()).orElse(null);
        if (productoExistente != null) {
            throw new IllegalArgumentException(
                "El producto ya existe en la base de datos");
        }

        // Convertir el DTO a entidad
        Producto producto = productoMapper.convierteaEntidad(productoDto);

        // Guardar el producto en la base de datos
        Producto productoGuardado = productoRepository.save(producto);

        return productoMapper.convierteaDto(productoGuardado);

    }

    //Listar Productos
    @Override
    @Transactional(readOnly = true)
    public List<ProductoDtoResponse> listarTodos() {
        
        return productoRepository.findAll()
                .stream()
                .map(productoMapper::convierteaDto)
                .toList();
    }

    //Consultar Producto por Id
    @Override 
    @Transactional (readOnly = true)
    public ProductoDtoResponse consultarPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado" + id));
        return productoMapper.convierteaDto(producto);
    }

    // Actualizar Producto
    @Override 
    @Transactional
    public ProductoDtoResponse actualizar(Long id, ProductoDto productoDto) {
        Producto productoEncontrado = productoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                    "Producto no encontrado" + id));

        // Actualizar Datos
        productoEncontrado.setNom(productoDto.getNomb());
        productoEncontrado.setDes(productoDto.getDescri());
        productoEncontrado.setPrecio(productoDto.getPrecio());
        productoEncontrado.setStock(productoDto.getStock());

        // Guardar cambios en la base de datos
        Producto productoActualizado = productoRepository.save(productoEncontrado);

        return productoMapper.convierteaDto(productoActualizado);
    }
    // Eliminar Producto
    @Override
    @Transactional
    public void eliminar(Long id) {

        if(!productoRepository.existsById(id)){
            throw new EntityNotFoundException("Producto con id " + id + " no encontrado");
        }
        productoRepository.deleteById(id);
      
    }
    }

