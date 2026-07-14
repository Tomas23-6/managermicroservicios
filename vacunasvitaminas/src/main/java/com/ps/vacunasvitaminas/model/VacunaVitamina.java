package com.ps.vacunasvitaminas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vacunas_vitaminas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VacunaVitamina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(nullable = false, length = 30)
    private String tipo; // "Vacuna" o "Vitamina"

    @Column(nullable = false, length = 100)
    private String laboratorio;

    @Column(name = "dosis_ml", nullable = false)
    private Double dosisMl;

    @Column(name = "dias_carencia", nullable = false)
    private Integer diasCarencia;
}