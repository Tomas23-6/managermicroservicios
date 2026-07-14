package com.ps.atencionesveterinarias.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AtencionResponseDTO {

    private Integer id;
    private LocalDate fechaAplicacion;
    private String observaciones;
    private Integer ganadoId;
    private Integer vacunaVitaminaId;
}
