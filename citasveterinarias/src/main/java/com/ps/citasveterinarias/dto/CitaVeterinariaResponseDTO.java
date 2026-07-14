package com.ps.citasveterinarias.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CitaVeterinariaResponseDTO {

    private Integer id;
    private LocalDate fechaCita;
    private String motivo;
    private String diagnostico;
    private Integer ganadoId;
    private Integer veterinarioId;
}
