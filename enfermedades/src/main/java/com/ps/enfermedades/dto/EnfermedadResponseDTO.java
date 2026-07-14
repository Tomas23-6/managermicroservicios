package com.ps.enfermedades.dto;

import lombok.Data;

@Data
public class EnfermedadResponseDTO {

    private Integer id;
    private String nombre;
    private String sintomasPrincipales;
    private String severidadBase;
    private Boolean esContagiosa;
}
