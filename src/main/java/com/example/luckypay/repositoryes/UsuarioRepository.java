package com.example.luckypay.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.luckypay.models.usuarios.TipoDocumento;
import com.example.luckypay.models.usuarios.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByTipoDocAndNumDoc1(TipoDocumento tipoDoc, String numDoc);

    boolean existsByTipoDocAndNumDoc(TipoDocumento tipoDoc, String numDoc);

    Usuario findByNumDoc1(String numDoc);

    Usuario findByNumDoc(String numDoc);

    @Query(value = "SELECT * FROM Usuarios WHERE num_Doc = :NumDoc", nativeQuery = true)
    Optional<Usuario> findByNumDocNative(@Param("NumDoc") String numDoc);

}