package com.example.luckypay.repositoryes;
import java.util.Optional;

<<<<<<< HEAD
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

=======
>>>>>>> 43e13dbd9dc210bd743c7f78a83fd6bbcaa88864
import com.example.luckypay.models.usuarios.TipoDocumento;
import com.example.luckypay.models.usuarios.Usuario;



public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // metodo para verificar si un usuario ya existe en la base de datos
    // esto es para validar que no se repita el tipo de documento y el numero de
    // documento
    boolean existsByTipoDocAndNumDoc(TipoDocumento tipoDoc, String numDoc);

<<<<<<< HEAD
    boolean existsByTipoDocAndNumDoc(TipoDocumento tipoDoc, String numDoc);

    Usuario findByNumDoc(String numDoc);

    @Query (value = "SELECT * FROM Usuarios WHERE num_Doc = :NumDoc", nativeQuery = true)
    Optional<Usuario> findByNumDocNative(@Param("NumDoc") String numDoc);

}
=======
      // Metodo para buscar un usuario por numero de documento
    Usuario findByNumDoc(String numDoc);
}
>>>>>>> 43e13dbd9dc210bd743c7f78a83fd6bbcaa88864
