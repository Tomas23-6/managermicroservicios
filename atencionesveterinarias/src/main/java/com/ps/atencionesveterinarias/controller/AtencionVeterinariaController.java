package com.ps.atencionesveterinarias.controller;

import com.ps.atencionesveterinarias.dto.AtencionRequestDTO;
import com.ps.atencionesveterinarias.dto.AtencionResponseDTO;
import com.ps.atencionesveterinarias.service.AtencionVeterinariaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/atencionesveterinarias")
@Tag(name = "Atenciones Veterinarias", description = "API para el registro de aplicaciones médicas (vacunas/vitaminas)")
public class AtencionVeterinariaController {

    @Autowired
    private AtencionVeterinariaService atencionService;

    @Operation(summary = "Listar atenciones", description = "Obtiene el historial de todas las atenciones médicas")
    @GetMapping
    public ResponseEntity<List<AtencionResponseDTO>> getAll() {
        return ResponseEntity.ok(atencionService.getAtenciones());
    }

    @Operation(summary = "Obtener atención por ID", description = "Busca un registro médico específico")
    @GetMapping("/{id}")
    public ResponseEntity<AtencionResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(atencionService.getAtencion(id));
    }

    @Operation(summary = "Registrar atención", description = "Registra una aplicación validando ganado y vacuna")
    @PostMapping
    public ResponseEntity<AtencionResponseDTO> create(@RequestBody AtencionRequestDTO request) {
        return new ResponseEntity<>(atencionService.saveAtencion(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar atención", description = "Corrige los datos de un registro médico")
    @PutMapping("/{id}")
    public ResponseEntity<AtencionResponseDTO> update(@PathVariable Integer id, @RequestBody AtencionRequestDTO request) {
        return ResponseEntity.ok(atencionService.updateAtencion(id, request));
    }

    @Operation(summary = "Eliminar atención", description = "Borra un registro de atención veterinaria")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        atencionService.deleteAtencion(id);
        return ResponseEntity.noContent().build();
    }
}