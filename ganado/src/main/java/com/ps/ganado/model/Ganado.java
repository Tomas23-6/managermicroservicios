package com.ps.ganado.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ganado")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ganado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 30)
    private String diio; // Dispositivo de Identificación Individual Oficial (Caravana)

    @Column(nullable = false, length = 50)
    private String especie;

    @Column(nullable = false, length = 50)
    private String raza;

    @Column(name = "peso_kilos", nullable = false)
    private Double pesoKilos;

    @Column(name = "propiedad_id", nullable = false)
    private Integer propiedadId;
}
