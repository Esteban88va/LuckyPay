package com.example.luckypay.servicesImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import javax.security.auth.login.CredentialException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.luckypay.dtos.loginRequestDto;
import com.example.luckypay.dtos.loginResquestDtoResponse;
import com.example.luckypay.exceptions.CustomExceptions.CredencialesInvalidasException;
import com.example.luckypay.models.auth.UsuarioAuth;
import com.example.luckypay.models.auth.UsuarioAuthRol;
import com.example.luckypay.repositoryes.UsuarioAuthRepository;
import com.example.luckypay.services.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServicesImpl implements AuthService {

    private static final int MAX_INTENTOS = 5;
    private static final int MINUTOS_BLOQUEO = 5;

    private final UsuarioAuthRepository usuarioAuthRepository;
    private final PasswordEncoder passwordEncoder;

    // noRollbackFor: si la contraseña es incorrecta lanzamos la excepción,
    // pero igual queremos guardar el contador de intentos fallidos.
    @Override
    @Transactional(noRollbackFor = CredencialesInvalidasException.class)
    public loginResquestDtoResponse login(loginRequestDto request) {

        // 1. Buscar el usuario (mensaje genérico para no revelar si existe)
        UsuarioAuth auth = usuarioAuthRepository
                .findByUser(request.getUsername().trim())
                .orElseThrow(() -> new CredencialesInvalidasException(
                        "Usuario o contraseña incorrectos"));

        // 2. Cuenta deshabilitada por un administrador
        if (!auth.isHabilitado()) {
            throw new CredencialesInvalidasException(
                    "La cuenta está deshabilitada. Contacte al administrador");
        }

        // 3. Cuenta bloqueada temporalmente
        if (auth.getBloqueadoHasta() != null
                && auth.getBloqueadoHasta().isAfter(LocalDateTime.now())) {
            throw new CredencialesInvalidasException(
                    "Cuenta bloqueada temporalmente por intentos fallidos. Intente más tarde");
        }

        // 4. Verificar contraseña contra el hash BCrypt
        if (!passwordEncoder.matches(request.getPassword(), auth.getPass())) {
            int intentos = auth.getIntentosFallidos() + 1;
            auth.setIntentosFallidos(intentos);

            if (intentos >= MAX_INTENTOS) {
                auth.setBloqueadoHasta(LocalDateTime.now().plusMinutes(MINUTOS_BLOQUEO));
                auth.setIntentosFallidos(0);
            }
            usuarioAuthRepository.save(auth);

            throw new CredencialesInvalidasException("Usuario o contraseña incorrectos");
        }

        // 5. Login correcto: reiniciar contadores
        auth.setIntentosFallidos(0);
        auth.setBloqueadoHasta(null);
        usuarioAuthRepository.save(auth);

        // 6. Roles activos del usuario (ej. ["ROLE_CLIENTE"])
        List<String> roles = auth.getRoles().stream()
                .filter(UsuarioAuthRol::isActivo)
                .map(ar -> ar.getRol().getNombre())
                .toList();

        String nombreCompleto = auth.getUsuario().getNom() + " " + auth.getUsuario().getApe();

        // 7. Token simple (UUID). Ver nota: el backend aún no lo valida.
        return loginResquestDtoResponse.builder()
                .id(auth.getId())
                .user(auth.getUser())
                .nombreCompleto(nombreCompleto)
                .roles(roles)
                .token(UUID.randomUUID().toString())
                .build();
    }
}