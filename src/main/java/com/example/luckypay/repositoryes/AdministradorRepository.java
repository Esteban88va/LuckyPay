package com.example.luckypay.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.luckypay.models.usuarios.Administrador;


public interface AdministradorRepository extends JpaRepository<Administrador, Long> {
    // Método para buscar un cliente por su número de documento

    // Buscar un administrador por su número de documento
    Optional<Administrador> findByNumDoc(String numDoc);

    // El número de documento puede repetirse entre distintos tipos de documento,
    // por eso se busca por la combinación tipo de documento + número
    Optional<Administrador> findByTipoDocIdAndNumDoc(Byte tipoDocId, String numDoc);
}