package com.example.luckypay.models.usuarios;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "estados_orden")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstadoOrden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    // El nombre identifica al estado, por eso no se puede repetir
    @Column(name = "nombre", nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(name = "descripcion", length = 255)
    private String descripcion;

    // Posicion del estado en el flujo (AGENDADA=1 ... ENTREGADA=5, CANCELADA=0)
    @Column(name = "orden", nullable = false)
    private int orden;

    // Un estado nuevo nace activo (@Builder.Default conserva el true)
    @Builder.Default
    @Column(name = "activo", nullable = false)
    private boolean activo = true;
}