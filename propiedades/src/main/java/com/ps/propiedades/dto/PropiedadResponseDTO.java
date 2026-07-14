package com.ps.propiedades.dto;

import lombok.Data;

@Data
public class PropiedadResponseDTO {
    private Integer id;
    private String nombre;
    private String rolAvaluo;
    private Double hectareas;
    private String comuna;
    private Integer productorId;
}
