package com.ps.atencionesveterinarias.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class AtencionRequestDTO {

    @NotNull(message = "La fecha de aplicación no puede ser nula")
    @PastOrPresent(message = "La fecha de aplicación no puede ser una fecha futura")
    private LocalDate fechaAplicacion;

    @Size(max = 255, message = "Las observaciones no pueden superar los 255 caracteres")
    private String observaciones;

    @NotNull(message = "El ID del ganado es obligatorio")
    @Positive(message = "El ID del ganado debe ser un número positivo")
    private Integer ganadoId;

    @NotNull(message = "El ID de la vacuna o vitamina es obligatorio")
    @Positive(message = "El ID de la vacuna o vitamina debe ser un número positivo")
    private Integer vacunaVitaminaId;
}