package com.ps.citasveterinarias.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CitaVeterinariaRequestDTO {

    @NotNull(message = "La fecha de la cita es obligatoria")
    @FutureOrPresent(message = "La fecha de la cita debe ser hoy o una fecha futura")
    private LocalDate fechaCita;

    @NotBlank(message = "El motivo de la cita es obligatorio")
    @Size(max = 255, message = "El motivo de la cita no puede superar los 255 caracteres")
    private String motivo;

    @Size(max = 255, message = "El diagnóstico no puede superar los 255 caracteres")
    private String diagnostico;

    @NotNull(message = "El ID del ganado es obligatorio")
    @Positive(message = "El ID del ganado debe ser un número positivo")
    private Integer ganadoId;

    @NotNull(message = "El ID del veterinario es obligatorio")
    @Positive(message = "El ID del veterinario debe ser un número positivo")
    private Integer veterinarioId;
}