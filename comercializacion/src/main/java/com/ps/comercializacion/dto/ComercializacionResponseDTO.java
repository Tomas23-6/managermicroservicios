package com.ps.comercializacion.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ComercializacionResponseDTO {

    private Integer id;
    private String codigoTransaccion;
    private LocalDate fechaVenta;
    private Double montoTotal;
    private String comprador;
    private Integer ganadoId;
}