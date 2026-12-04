package com.example.luckypay.models.usuarios;

import com.example.luckypay.models.auth.Rol;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table (name="cargo_empleado")
@Getter
@NoArgsConstructor
public class CargosEmpleados {

    @Id
    @GeneratedValue (strategy=GenerationType.IDENTITY)
    private Byte id;

    @Column (nullable=false,unique=true)
    private String cargoEmpl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="rol_id", nullable=false)
    private Rol rol;

}
