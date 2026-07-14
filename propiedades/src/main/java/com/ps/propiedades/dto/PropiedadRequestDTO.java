package com.ps.propiedades.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PropiedadRequestDTO {

    @NotBlank(message = "El nombre de la propiedad es obligatorio")
    @Size(max = 120, message = "El nombre de la propiedad no puede superar los 120 caracteres")
    private String nombre;

    @NotBlank(message = "El Rol de avalúo es obligatorio")
    @Size(max = 30, message = "El Rol de avalúo no puede superar los 30 caracteres")
    private String rolAvaluo;

    @NotNull(message = "Las hectáreas no pueden ser nulas")
    @Positive(message = "Las hectáreas deben ser un número mayor a cero")
    private Double hectareas;

    @NotBlank(message = "La comuna es obligatoria")
    @Size(max = 100, message = "La comuna no puede superar los 100 caracteres")
    private String comuna;

    @NotNull(message = "El ID del productor es obligatorio")
    @Positive(message = "El ID del productor debe ser un número positivo")
    private Integer productorId;
}