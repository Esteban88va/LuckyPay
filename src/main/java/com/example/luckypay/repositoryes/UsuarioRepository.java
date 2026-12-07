package com.example.luckypay.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.luckypay.models.usuarios.TipoDocumento;
import com.example.luckypay.models.usuarios.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // metodo para verificar si un usuario ya existe en la base de datos
    // esto es para validar que no se repita el tipo de documento y el numero de
    // documento
    boolean existsByTipoDocAndNumDoc(TipoDocumento tipoDoc, String numDoc);

    // Metodo para buscar un usuario por numero de documento
    Usuario findByNumDoc(String numDoc);

    // Busca un usuario por numero de documento con consulta nativa
    @Query(value = "SELECT * FROM Usuarios WHERE num_Doc = :NumDoc", nativeQuery = true)
    Optional<Usuario> findByNumDocNative(@Param("NumDoc") String numDoc);
}