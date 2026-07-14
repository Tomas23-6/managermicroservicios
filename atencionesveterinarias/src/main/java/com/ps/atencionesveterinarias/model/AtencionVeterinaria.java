package com.ps.atencionesveterinarias.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "atenciones_veterinarias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AtencionVeterinaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "fecha_aplicacion", nullable = false)
    private LocalDate fechaAplicacion;

    @Column(length = 255)
    private String observaciones;

    @Column(name = "ganado_id", nullable = false)
    private Integer ganadoId;

    @Column(name = "vacuna_vitamina_id", nullable = false)
    private Integer vacunaVitaminaId;
}
