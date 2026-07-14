package com.ps.ganado.dto;

import lombok.Data;

@Data
public class GanadoResponseDTO {

    private Integer id;
    private String diio;
    private String especie;
    private String raza;
    private Double pesoKilos;
    private Integer propiedadId;
}
