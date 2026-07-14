package com.ps.vacunasvitaminas.dto;

import lombok.Data;

@Data
public class VacunaVitaminaResponseDTO {

    private Integer id;
    private String nombre;
    private String tipo;
    private String laboratorio;
    private Double dosisMl;
    private Integer diasCarencia;
}
