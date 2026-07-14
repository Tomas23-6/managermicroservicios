package com.ps.citasveterinarias.controller;

import com.ps.citasveterinarias.dto.CitaVeterinariaRequestDTO;
import com.ps.citasveterinarias.dto.CitaVeterinariaResponseDTO;
import com.ps.citasveterinarias.dto.CitaVeterinariaResponseDTO;
import com.ps.citasveterinarias.service.CitaVeterinariaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/citasveterinarias")
@Tag(name = "Citas Veterinarias", description = "API para agendamiento y control de citas médicas")
public class CitaVeterinariaController {

    @Autowired
    private CitaVeterinariaService citaService;

    @Operation(summary = "Listar citas", description = "Obtiene todas las citas veterinarias programadas")
    @GetMapping
    public ResponseEntity<List<CitaVeterinariaResponseDTO>> getAll() {
        return ResponseEntity.ok(citaService.getCitas());
    }

    @Operation(summary = "Obtener cita por ID", description = "Retorna el detalle de una cita específica")
    @GetMapping("/{id}")
    public ResponseEntity<CitaVeterinariaResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(citaService.getCita(id));
    }

    @Operation(summary = "Agendar cita", description = "Crea una cita validando la existencia del ganado y del veterinario")
    @PostMapping
    public ResponseEntity<CitaVeterinariaResponseDTO> create(@RequestBody CitaVeterinariaRequestDTO request) {
        return new ResponseEntity<>(citaService.saveCita(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar cita", description = "Modifica los datos o diagnóstico de una cita")
    @PutMapping("/{id}")
    public ResponseEntity<CitaVeterinariaResponseDTO> update(@PathVariable Integer id, @RequestBody CitaVeterinariaRequestDTO request) {
        return ResponseEntity.ok(citaService.updateCita(id, request));
    }

    @Operation(summary = "Cancelar cita", description = "Elimina una cita del sistema")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        citaService.deleteCita(id);
        return ResponseEntity.noContent().build();
    }
}