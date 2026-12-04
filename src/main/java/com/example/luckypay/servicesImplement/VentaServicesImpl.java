package com.example.luckypay.servicesImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.luckypay.dtos.VentaDto;
import com.example.luckypay.models.Administrador;
import com.example.luckypay.models.Venta;
import com.example.luckypay.repositoryes.AdministradorRepository;
import com.example.luckypay.repositoryes.VentaRepository;
import com.example.luckypay.services.VentaService;

@Service
public class VentaServicesImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final AdministradorRepository administradorRepository;

    // Inyección por constructor (Spring Boot la detecta automáticamente sin @Autowired)
    public VentaServicesImpl(VentaRepository ventaRepository, AdministradorRepository administradorRepository) {
        this.ventaRepository = ventaRepository;
        this.administradorRepository = administradorRepository;
    }

    @Override
    public List<Venta> listarVentas() {
        return ventaRepository.findAll();
    }

    @Override
    public Optional<Venta> buscarPorId(Long id) {
        return ventaRepository.findById(id);
    }

    @Override
    public Venta guardarVenta(VentaDto ventaDTO) {
        Administrador usuario = administradorRepository.findById(ventaDTO.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Venta venta = new Venta();
        venta.setTotal(ventaDTO.getTotal());
        venta.setFechaHora(LocalDateTime.now());
        venta.setUsuario(usuario);

        return ventaRepository.save(venta);
    }

    @Override
    public void eliminarVenta(Long id) {
        ventaRepository.deleteById(id);
    }
}