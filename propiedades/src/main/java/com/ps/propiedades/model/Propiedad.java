package com.ps.propiedades.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "propiedades")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Propiedad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(name = "rol_avaluo", nullable = false, unique = true, length = 30)
    private String rolAvaluo;

    @Column(nullable = false)
    private Double hectareas;

    @Column(nullable = false, length = 100)
    private String comuna;

    @Column(name = "productor_id", nullable = false)
    private Integer productorId;
}
