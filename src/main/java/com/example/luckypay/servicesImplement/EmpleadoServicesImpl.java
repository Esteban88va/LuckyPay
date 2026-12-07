package com.example.luckypay.servicesImplement;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.EmpleadoDto;
import com.example.luckypay.dtos.EmpleadoDtoResponse;
import com.example.luckypay.mappers.EmpleadoMapper;
import com.example.luckypay.models.auth.Rol;
import com.example.luckypay.models.auth.UsuarioAuth;
import com.example.luckypay.models.auth.UsuarioAuthRol;
import com.example.luckypay.models.usuarios.CargosEmpleados;
import com.example.luckypay.models.usuarios.Empleado;
import com.example.luckypay.models.usuarios.TipoDocumento;
import com.example.luckypay.repositoryes.CargoEmpleadoRepository;
import com.example.luckypay.repositoryes.EmpleadoRepository;
import com.example.luckypay.repositoryes.RolRepository;
import com.example.luckypay.repositoryes.TipoDocumentoRepository;
import com.example.luckypay.repositoryes.UsuarioAuthRepository;
import com.example.luckypay.repositoryes.UsuarioAuthRolRepository;
import com.example.luckypay.services.EmpleadoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmpleadoServicesImpl implements EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final CargoEmpleadoRepository cargoRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final UsuarioAuthRepository usuarioAuthRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmpleadoMapper empleadoMapper;
    private final UsuarioAuthRolRepository usuarioAuthRolRepository;

    // Guardar o crear Empleado
    @Override
    @Transactional
    public EmpleadoDtoResponse guardar(EmpleadoDto dto) {

        // 1. Validar que el nombre de usuario no exista
        if (usuarioAuthRepository.existsByUser(dto.getUser())) {
            throw new IllegalArgumentException(
                    "El nombre de usuario ya está registrado");
        }

        // 2. Buscar el tipo de documento y el cargo
        TipoDocumento tipoDoc = tipoDocumentoRepository.findById(dto.getTipoDoc())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró tipo de documento con id: " + dto.getTipoDoc()));

        CargosEmpleados cargo = buscarCargo(dto.getCargo());

        // 3. Convertir DTO a entidad y completar lo que el mapper ignora
        Empleado empleado = empleadoMapper.toEntidad(dto);
        empleado.setId(null);
        empleado.setTipoDoc(tipoDoc);
        empleado.setCargo(cargo);

        Empleado guardado = empleadoRepository.save(empleado);

        // 4. Crear la cuenta de acceso con la contraseña encriptada
        UsuarioAuth auth = UsuarioAuth.builder()
                .usuario(guardado)
                .user(dto.getUser())
                .pass(passwordEncoder.encode(dto.getPassword()))
                .build();
// 5. Asignarle el rol de empleado (si no existe, se crea)
Rol rolEmpleado = rolRepository.buscarPorNombre("ROLE_EMPLEADO")
        .orElseGet(() -> rolRepository.save(Rol.builder()
                .nombre("ROLE_EMPLEADO")
                .descripcion("Empleado de la tienda y el taller")
                .build()));

UsuarioAuthRol usuarioAuthRol = UsuarioAuthRol.builder()
        .usuarioAuth(auth)
        .rol(rolEmpleado)
        .fechaAsignacion(LocalDateTime.now())
        .build();

auth.getRoles().add(usuarioAuthRol);
usuarioAuthRepository.save(auth);
            auth.getRoles().add(usuarioAuthRol);
        usuarioAuthRepository.save(auth);

        return empleadoMapper.toDto(empleado);
    }
    

    // Listar empleados
    @Override
    @Transactional(readOnly = true)
    public List<EmpleadoDtoResponse> listraEmpl() {
        return empleadoRepository.findAll()
                .stream()
                .map(empleadoMapper::toDto)
                .toList();
    }

    // Empleado por id
    @Override
    @Transactional(readOnly = true)
    public EmpleadoDtoResponse EmplId(long id) {
        return empleadoMapper.toDto(buscarEntidad(id));
    }

    // Empleado por tipo y número de documento
    @Override
    @Transactional(readOnly = true)
    public EmpleadoDtoResponse buscarPorDocumento(Byte tipoDocId, String numDoc) {
        return empleadoRepository.findAll().stream()
                .filter(e -> String.valueOf(e.getTipoDoc().getId())
                        .equals(String.valueOf(tipoDocId))
                        && String.valueOf(e.getNumDoc()).equals(numDoc))
                .findFirst()
                .map(empleadoMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró empleado con ese documento"));
    }

    // Actualizar empleado
    @Override
    @Transactional
    public EmpleadoDtoResponse Emplupdate(Long id, EmpleadoDto dto) {
        Empleado empleado = buscarEntidad(id);

        // Atributos heredados de Usuario
        empleado.setNom(dto.getNomb());
        empleado.setApe(dto.getApell());
        empleado.setDir(dto.getDirec());
        empleado.setTel(dto.getTele());

        // Atributos propios del empleado
        if (dto.getCargo() != null) {
            empleado.setCargo(buscarCargo(dto.getCargo()));
        }
        if (dto.getSueldo() != null) {
            empleado.setSueldo(dto.getSueldo());
        }

        return empleadoMapper.toDto(empleadoRepository.save(empleado));
    }

    // Eliminar empleado
    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!empleadoRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "No se encontró empleado con id: " + id);
        }

        // Primero se borra su cuenta de acceso, porque depende del usuario
        if (usuarioAuthRepository.existsById(id)) {
            usuarioAuthRepository.deleteById(id);
        }
        empleadoRepository.deleteById(id);
    }

    private Empleado buscarEntidad(Long id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró empleado con id: " + id));
    }

    private CargosEmpleados buscarCargo(Byte idCargo) {
        return cargoRepository.findById(idCargo.longValue())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró cargo con id: " + idCargo));
    }
}