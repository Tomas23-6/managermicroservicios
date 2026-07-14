package com.ps.comercializacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ComercializacionRequestDTO {

    @NotBlank(message = "El código de transacción es obligatorio")
    @Size(max = 50, message = "El código de transacción no puede superar los 50 caracteres")
    private String codigoTransaccion;

    @NotNull(message = "La fecha de venta es obligatoria")
    @PastOrPresent(message = "La fecha de venta no puede ser una fecha futura")
    private LocalDate fechaVenta;

    @NotNull(message = "El monto total es obligatorio")
    @Positive(message = "El monto total debe ser un valor positivo superior a cero")
    private Double montoTotal;

    @NotBlank(message = "El nombre del comprador es obligatorio")
    @Size(max = 150, message = "El nombre del comprador no puede superar los 150 caracteres")
    private String comprador;

    @NotNull(message = "El ID del ganado es obligatorio")
    @Positive(message = "El ID del ganado debe ser un número positivo")
    private Integer ganadoId;
}