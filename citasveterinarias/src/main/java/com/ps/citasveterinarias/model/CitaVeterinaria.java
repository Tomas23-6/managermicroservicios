package com.ps.citasveterinarias.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "citas_veterinarias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CitaVeterinaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "fecha_cita", nullable = false)
    private LocalDate fechaCita;

    @Column(nullable = false, length = 255)
    private String motivo;

    @Column(length = 255)
    private String diagnostico;

    @Column(name = "ganado_id", nullable = false)
    private Integer ganadoId;

    @Column(name = "veterinario_id", nullable = false)
    private Integer veterinarioId;
}
