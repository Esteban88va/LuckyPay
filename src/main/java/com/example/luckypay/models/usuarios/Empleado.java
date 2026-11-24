package com.example.luckypay.models.usuarios;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table (name = "empleados")
@PrimaryKeyJoinColumn (name="empleados_id")
@Getter@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Empleado extends Usuario {
    
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn (name="tipo_emple", nullable=false)
    private CargosEmpleados cargo;
    private double sueldo;



}
