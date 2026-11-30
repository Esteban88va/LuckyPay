package com.example.luckypay.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.luckypay.models.usuarios.Administrador;


public interface AdministradorRepository extends JpaRepository<Administrador, Long> {

}