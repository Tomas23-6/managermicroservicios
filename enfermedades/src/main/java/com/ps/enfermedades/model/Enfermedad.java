package com.ps.enfermedades.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "enfermedades")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Enfermedad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(name = "sintomas_principales", nullable = false, length = 255)
    private String sintomasPrincipales;

    @Column(name = "severidad_base", nullable = false, length = 30)
    private String severidadBase; // Ej: Baja, Media, Alta

    @Column(name = "es_contagiosa", nullable = false)
    private Boolean esContagiosa;
}
