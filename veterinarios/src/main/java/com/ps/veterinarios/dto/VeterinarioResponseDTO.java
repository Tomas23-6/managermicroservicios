package com.ps.veterinarios.dto;

import lombok.Data;

@Data
public class VeterinarioResponseDTO {

    private Integer id;
    private String nombre;
    private String licenciaProfesional;
    private String especialidad;
    private String telefono;
}
