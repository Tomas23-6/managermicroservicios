package com.ps.notificaciones.controller;

import com.ps.notificaciones.dto.NotificacionRequestDTO;
import com.ps.notificaciones.dto.NotificacionResponseDTO;
import com.ps.notificaciones.service.NotificacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notificaciones")
@Tag(name = "Notificaciones", description = "API para la emisión y seguimiento de alertas a productores")
public class NotificacionController {

    @Autowired
    private NotificacionService notificacionService;

    @Operation(summary = "Listar notificaciones", description = "Obtiene todas las alertas generadas en el sistema")
    @GetMapping
    public ResponseEntity<List<NotificacionResponseDTO>> getAll() {
        return ResponseEntity.ok(notificacionService.getNotificaciones());
    }

    @Operation(summary = "Obtener notificación por ID", description = "Busca una alerta específica")
    @GetMapping("/{id}")
    public ResponseEntity<NotificacionResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(notificacionService.getNotificacion(id));
    }

    @Operation(summary = "Crear notificación", description = "Genera una nueva alerta validando la existencia del productor destino")
    @PostMapping
    public ResponseEntity<NotificacionResponseDTO> create(@RequestBody NotificacionRequestDTO request) {
        return new ResponseEntity<>(notificacionService.saveNotificacion(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar estado", description = "Modifica una notificación (ej. marcar como leída)")
    @PutMapping("/{id}")
    public ResponseEntity<NotificacionResponseDTO> update(@PathVariable Integer id, @RequestBody NotificacionRequestDTO request) {
        return ResponseEntity.ok(notificacionService.updateNotificacion(id, request));
    }

    @Operation(summary = "Eliminar notificación", description = "Borra una alerta del sistema")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        notificacionService.deleteNotificacion(id);
        return ResponseEntity.noContent().build();
    }
}