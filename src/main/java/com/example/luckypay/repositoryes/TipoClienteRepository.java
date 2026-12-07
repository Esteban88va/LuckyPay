package com.example.luckypay.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.luckypay.models.usuarios.TiposCliente;



public interface TipoClienteRepository extends JpaRepository<TiposCliente, Byte> {

}
