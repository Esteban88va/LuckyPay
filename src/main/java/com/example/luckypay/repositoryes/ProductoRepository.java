package com.example.luckypay.repositoryes;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.luckypay.models.producto.Producto;



public interface ProductoRepository extends JpaRepository<Producto, Long> {

    //Metodo para buscar un producto por su nombre
    Optional<Producto>  findByNom(String nom);

    boolean existsByNom(String nom);

}
