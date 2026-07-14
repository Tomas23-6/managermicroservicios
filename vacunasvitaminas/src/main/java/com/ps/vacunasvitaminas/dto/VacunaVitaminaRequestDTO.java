package com.ps.vacunasvitaminas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class VacunaVitaminaRequestDTO {

    @NotBlank(message = "El nombre del insumo es obligatorio")
    @Size(max = 100, message = "El nombre del insumo no puede superar los 100 caracteres")
    private String nombre;

    @NotBlank(message = "El tipo es obligatorio")
    @Size(max = 30, message = "El tipo no puede superar los 30 caracteres")
    @Pattern(regexp = "^(Vacuna|Vitamina)$", message = "El tipo solo puede ser 'Vacuna' o 'Vitamina'")
    private String tipo;

    @NotBlank(message = "El laboratorio es obligatorio")
    @Size(max = 100, message = "El laboratorio no puede superar los 100 caracteres")
    private String laboratorio;

    @NotNull(message = "La dosis en ml es obligatoria")
    @Positive(message = "La dosis debe ser un número positivo mayor a cero")
    private Double dosisMl;

    @NotNull(message = "Los días de carencia son obligatorios")
    @PositiveOrZero(message = "Los días de carencia no pueden ser negativos")
    private Integer diasCarencia;
}