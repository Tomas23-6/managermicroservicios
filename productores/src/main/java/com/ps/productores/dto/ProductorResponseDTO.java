package com.ps.productores.dto;

import lombok.Data;

@Data
public class ProductorResponseDTO {
    private Integer id;
    private String nombre;
    private String rut;
    private String email;
    private String telefono;
    private String clasificacion;

}
