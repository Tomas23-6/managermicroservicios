package com.ps.veterinarios.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class VeterinarioRequestDTO {

    @NotBlank(message = "El nombre del veterinario es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @NotBlank(message = "La licencia profesional es obligatoria")
    @Size(max = 50, message = "La licencia profesional no puede superar los 50 caracteres")
    private String licenciaProfesional;

    @NotBlank(message = "La especialidad es obligatoria")
    @Size(max = 100, message = "La especialidad no puede superar los 100 caracteres")
    private String especialidad;

    @Size(max = 20, message = "El teléfono no puede superar los 20 caracteres")
    private String telefono;
}