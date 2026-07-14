package com.ps.ganado.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class GanadoRequestDTO {

    @NotBlank(message = "El código DIIO es obligatorio")
    @Size(max = 30, message = "El código DIIO no puede superar los 30 caracteres")
    private String diio;

    @NotBlank(message = "La especie es obligatoria")
    @Size(max = 50, message = "La especie no puede superar los 50 caracteres")
    private String especie;

    @NotBlank(message = "La raza es obligatoria")
    @Size(max = 50, message = "La raza no puede superar los 50 caracteres")
    private String raza;

    @NotNull(message = "El peso es obligatorio")
    @Positive(message = "El peso debe ser un número mayor a cero")
    private Double pesoKilos;

    @NotNull(message = "El ID de la propiedad es obligatorio")
    @Positive(message = "El ID de la propiedad debe ser un número positivo")
    private Integer propiedadId;
}