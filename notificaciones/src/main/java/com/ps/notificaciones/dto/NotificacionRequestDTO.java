package com.ps.notificaciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class NotificacionRequestDTO {

    @NotBlank(message = "El mensaje de la notificación es obligatorio")
    @Size(max = 255, message = "El mensaje no puede superar los 255 caracteres")
    private String mensaje;

    @NotNull(message = "La fecha de envío es obligatoria")
    @PastOrPresent(message = "La fecha de envío debe ser hoy o una fecha pasada")
    private LocalDate fechaEnvio;

    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 30, message = "El estado no puede superar los 30 caracteres")
    @Pattern(regexp = "^(PENDIENTE|ENVIADO|LEIDO)$", message = "El estado solo puede ser: PENDIENTE, ENVIADO o LEIDO")
    private String estado;

    @NotNull(message = "El ID del productor es obligatorio")
    @Positive(message = "El ID del productor debe ser un número positivo")
    private Integer productorId;
}