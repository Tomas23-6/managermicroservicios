package com.ps.productores.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductorRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 a 100 caracteres")
    private String nombre;

    @NotBlank(message = "El RUT es obligatorio")
    @Size(max = 20, message = "El RUT no puede superar los 20 caracteres")
    private String rut;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Debe ingresar un email valido")
    @Size(max = 100, message = "El email no puede superar los 100 caracteres")
    private String email;

    @Size(max = 20, message = "El teléfono no puede superar los 20 caracteres")
    private String telefono;

    @NotBlank(message = "La clasificación es obligatoria")
    @Size(max = 50, message = "La clasificación no puede superar los 50 caracteres")
    @Pattern(regexp = "^(Pequeño|Mediano|Alto)$", message = "La clasificación solo puede ser 'Pequeño', 'Mediano' o 'Alto'")
    private String clasificacion;
}