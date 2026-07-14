package com.ps.notificaciones.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class NotificacionResponseDTO {

    private Integer id;
    private String mensaje;
    private LocalDate fechaEnvio;
    private String estado;
    private Integer productorId;
}
