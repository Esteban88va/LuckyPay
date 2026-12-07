package com.example.luckypay.models.producto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.SuperBuilder;

@Entity 
@Table (name="productos")
@Inheritance (strategy = InheritanceType.JOINED)
@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
@SuperBuilder 

public class Producto {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name="nombres", nullable = false, length = 100)
    private String nom;
    
    @Column (name="descripcion", nullable = false, length = 200)
    private String des;

    @Column (name="precio", nullable = false)
    private Double precio;

    @Column (name="stock", nullable = false)
    private Integer stock;

    
}
