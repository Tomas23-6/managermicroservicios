package com.ps.enfermedades.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EnfermedadRequestDTO {

    @NotBlank(message = "El nombre de la enfermedad es obligatorio")
    @Size(max = 100, message = "El nombre de la enfermedad no puede superar los 100 caracteres")
    private String nombre;

    @NotBlank(message = "Los síntomas principales son obligatorios")
    @Size(max = 255, message = "Los síntomas principales no pueden superar los 255 caracteres")
    private String sintomasPrincipales;

    @NotBlank(message = "La severidad base es obligatoria")
    @Size(max = 30, message = "La severidad base no puede superar los 30 caracteres")
    @Pattern(regexp = "^(Baja|Media|Alta)$", message = "La severidad base debe ser únicamente: Baja, Media o Alta")
    private String severidadBase;

    @NotNull(message = "Debe especificar si la enfermedad es contagiosa")
    private Boolean esContagiosa;
}