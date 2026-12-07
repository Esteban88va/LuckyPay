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
    /*
     * Transactional garantiza que todas las operaciones de base de datos dentro de
     * un método se ejecuten como una única unidad de trabajo indivisible (todo se
     * guarda o todo
     * se deshace si algo falla). Si ocurre una excepción que provoque rollback, se
     * revierten los cambios realizados dentro de ella.
     * import org.springframework.transaction.annotation.Transactional;
     */
    @Transactional
    public UsuarioDtoResponse guardar(UsuarioDto usuarioDto) {

        // 1. Validar que el username no exista
        if (usuarioAuthRepository.existsByUser(usuarioDto.getUser())) {
            throw new IllegalArgumentException(
                    "El user de usuario ya se encuentra registrado");
        }

        // 2. Validar que el tipo de documento exista
        TipoDocumento tipoDocumento = tipoDocumentoRepository
                .findById(usuarioDto.getTipoDoc())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Tipo de documento no encontrado"));

        // 3. Validar que el documento no esté registrado
        if (usuarioRepository.existsByTipoDocAndNumDoc(
                tipoDocumento, usuarioDto.getNumDoc())) {

            throw new IllegalArgumentException(
                    "El documento ya se encuentra registrado");
        }

        // 4. Validar que la ciudad exista
        Ciudad ciudad = ciudadRepository.findById(usuarioDto.getCiudad())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Ciudad no encontrada"));

        // 5. Convertir DTO a entidad Usuario
        Usuario usuario = usuarioMapper.convierteaEntidad(usuarioDto);

        // los datos que no se optinene desde el mapper, se asignan manualmente, como el
        // id, tipo de documento y ciudad.
        usuario.setId(null);
        usuario.setTipoDoc(tipoDocumento);
        usuario.setCiudad(ciudad);

        // 6. Guardar Usuario
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        // 7. Crear las credenciales de autenticación
        UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                .usuario(usuarioGuardado)
                .user(usuarioDto.getUser())
                // Encriptar la contraseña antes de guardarla
                // uso de passwordEncoder para encriptar la contraseña antes de guardarla en la
                // base de datos. Esto es una buena práctica de seguridad para proteger las
                // contraseñas de los usuarios.
                // mediante metodo encode() de PasswordEncoder, que aplica un algoritmo de
                // hashing a la contraseña proporcionada. El resultado es una versión encriptada
                // de la contraseña que se almacena en la base de datos en lugar de la
                // contraseña en texto plano.

                .pass(passwordEncoder.encode(usuarioDto.getPassword()))
                .habilitado(true)
                .build();

        // 8. Guardar credenciales
        usuarioAuthRepository.save(usuarioAuth);

        // 8. Retornar información del usuario
        return usuarioMapper.convierteaDto(usuarioGuardado);

    }

    @Override
public void eliminar(Long id) {
    usuarioRepository.deleteById(id);
}



    // Listar todos los Usuarios
    @Override
    // el readOnly = true indica que la transacción es de solo lectura, lo que
    // significa que no se realizarán cambios en la base de datos durante la
    // ejecución del método. Esto puede mejorar el rendimiento y la eficiencia de la
    // consulta.
    @Transactional(readOnly = true)
    public List<UsuarioDtoResponse> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::convierteaDto)
                .toList();
    }

    // consultar Usuario po Id
    @Override
    @Transactional(readOnly = true)
    public UsuarioDtoResponse buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado" + id));
        return usuarioMapper.convierteaDto(usuario);
    }

    // consultar Usuario por numero de documento
    @Transactional(readOnly = true)
    public UsuarioDtoResponse buscarPorNumDoc(String numDoc) {
        Usuario usuario = usuarioRepository.findByNumDoc(numDoc);
        if (usuario == null) {
            throw new EntityNotFoundException(
                    "Usuario con numero de documento: " + numDoc + " no encontrado");
        }
        return usuarioMapper.convierteaDto(usuario);
    }

    // Actualizar usuario
    @Override
    @Transactional
    public UsuarioDtoResponse actualizar(Long id, UsuarioDto usuarioDto) {
        Usuario usuarioEncotrado = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontro Usuario con Id, " + id));

        // validar ciudad, si no existe, lanzar excepción
        Ciudad ciudad = ciudadRepository.findById(usuarioDto.getCiudad())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Ciudad no encontrada"));

        // Actualizar Datos
        usuarioEncotrado.setNom(usuarioDto.getNomb());
        usuarioEncotrado.setApe(usuarioDto.getApell());
        usuarioEncotrado.setDir(usuarioDto.getDirec());
        usuarioEncotrado.setTel(usuarioDto.getTele());
        usuarioEncotrado.setCiudad(ciudad);

        // el numero de documento y el tipo de documento no se actualizan, ya que son
        // datos sensibles y no deberían cambiarse una vez que se han registrado.

        Usuario usuarioActualizado = usuarioRepository.save(usuarioEncotrado);

        return usuarioMapper.convierteaDto(usuarioActualizado);
    }

}
    