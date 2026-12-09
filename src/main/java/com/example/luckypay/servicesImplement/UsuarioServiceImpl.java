package com.example.luckypay.servicesImplement;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.UsuarioDto;
import com.example.luckypay.dtos.UsuarioDtoResponse;
import com.example.luckypay.mappers.UsuarioMapper;
import com.example.luckypay.models.auth.UsuarioAuth;
import com.example.luckypay.models.usuarios.Ciudad;
import com.example.luckypay.models.usuarios.TipoDocumento;
import com.example.luckypay.models.usuarios.Usuario;
import com.example.luckypay.repositoryes.CiudadRepository;
import com.example.luckypay.repositoryes.TipoDocumentoRepository;
import com.example.luckypay.repositoryes.UsuarioAuthRepository;
import com.example.luckypay.repositoryes.UsuarioRepository;
import com.example.luckypay.services.UsuarioService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final UsuarioAuthRepository usuarioAuthRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final CiudadRepository ciudadRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UsuarioDtoResponse guardar(UsuarioDto usuarioDto) {
        // 1. Validar que el username no exista
        if (usuarioAuthRepository.existsByUser(usuarioDto.getUser())) {
            throw new IllegalArgumentException("El username ya se encuentra registrado");
        }

        // 2. Validar que el tipo de documento exista
        TipoDocumento tipoDocumento = tipoDocumentoRepository.findById(usuarioDto.getTipoDoc())
                .orElseThrow(() -> new EntityNotFoundException("Tipo de documento no encontrado"));

        // 3. Validar que el documento no esté registrado
        if (usuarioRepository.existsByTipoDocAndNumDoc(tipoDocumento, usuarioDto.getNumDoc())) {
            throw new IllegalArgumentException("El documento ya se encuentra registrado");
        }

        // 4. Validar que la ciudad exista
        Ciudad ciudad = ciudadRepository.findById(usuarioDto.getCiudad())
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        // 5. Convertir DTO a entidad Usuario y asignar relaciones manualmente
        Usuario usuario = usuarioMapper.convierteaEntidad(usuarioDto);
        usuario.setId(null);
        usuario.setTipoDoc(tipoDocumento);
        usuario.setCiudad(ciudad);

        // 6. Guardar Usuario
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        // 7. Crear y guardar credenciales de autenticación con contraseña encriptada
        UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                .usuario(usuarioGuardado)
                .user(usuarioDto.getUser())
                .pass(passwordEncoder.encode(usuarioDto.getPassword()))
                .habilitado(true)
                .build();

        usuarioAuthRepository.save(usuarioAuth);

        // 8. Retornar respuesta
        return usuarioMapper.convierteaDto(usuarioGuardado);
    }

    @Override
<<<<<<< HEAD
public List<UsuarioDtoResponse> listarTodos() {
    return usuarioRepository.findAll()
            .stream()
            .map(usuarioMapper::convierteaDto)
            .toList();
}

    @Override
    public UsuarioDtoResponse buscarPorId(Long id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public UsuarioDtoResponse buscarPorNumDoc(String numDoc) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public UsuarioDtoResponse actualizar(Long id, UsuarioDto usuarioDto) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
=======
    @Transactional
>>>>>>> adb8e96986ad2c0f342bc7f97f3cc41e465a8df0
    public void eliminar(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new EntityNotFoundException("Usuario no encontrado con id: " + id);
        }
        usuarioRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioDtoResponse> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::convierteaDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioDtoResponse buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + id));
        return usuarioMapper.convierteaDto(usuario);
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioDtoResponse buscarPorNumDoc(String numDoc) {
        Usuario usuario = usuarioRepository.findByNumDoc(numDoc);
        if (usuario == null) {
            throw new EntityNotFoundException(
                    "Usuario con número de documento " + numDoc + " no encontrado");
        }
        return usuarioMapper.convierteaDto(usuario);
    }

    @Override
    @Transactional
    public UsuarioDtoResponse actualizar(Long id, UsuarioDto usuarioDto) {
        Usuario usuarioEncontrado = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró Usuario con id: " + id));

        Ciudad ciudad = ciudadRepository.findById(usuarioDto.getCiudad())
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        // Actualizar datos permitidos (tipo de documento y número de documento no se modifican)
        usuarioEncontrado.setNom(usuarioDto.getNomb());
        usuarioEncontrado.setApe(usuarioDto.getApell());
        usuarioEncontrado.setDir(usuarioDto.getDirec());
        usuarioEncontrado.setTel(usuarioDto.getTele());
        usuarioEncontrado.setCiudad(ciudad);

        Usuario usuarioActualizado = usuarioRepository.save(usuarioEncontrado);
        return usuarioMapper.convierteaDto(usuarioActualizado);
    }
}