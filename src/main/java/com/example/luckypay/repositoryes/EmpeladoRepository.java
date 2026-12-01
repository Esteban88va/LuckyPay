package com.example.luckypay.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.luckypay.models.usuarios.Empleado;

public interface EmpeladoRepository extends JpaRepository<Empleado, Long> {

    Empleado findByTipoDocumentoIdAndNumDocumento(Long tipoDocumentoId, String numDocumento);

}
