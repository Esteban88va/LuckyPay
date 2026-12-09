package com.example.luckypay.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.luckypay.models.usuarios.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    // Busca por el id del tipo de documento y el número de documento
    Empleado findByTipoDocIdAndNumDoc(Byte tipoDocId, String numDoc);

}