package com.ps.enfermedades.controller;

import com.ps.enfermedades.dto.EnfermedadRequestDTO;
import com.ps.enfermedades.dto.EnfermedadResponseDTO;
import com.ps.enfermedades.service.EnfermedadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/enfermedades")
@Tag(name = "Enfermedades", description = "API para el catálogo de patologías y enfermedades")
public class EnfermedadController {

    @Autowired
    private EnfermedadService enfermedadService;

    @Operation(summary = "Listar enfermedades", description = "Obtiene el catálogo completo de enfermedades")
    @GetMapping
    public ResponseEntity<List<EnfermedadResponseDTO>> getAll() {
        return ResponseEntity.ok(enfermedadService.getEnfermedades());
    }

    @Operation(summary = "Obtener enfermedad por ID", description = "Busca los síntomas y detalles de una patología específica")
    @GetMapping("/{id}")
    public ResponseEntity<EnfermedadResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(enfermedadService.getEnfermedad(id));
    }

    @Operation(summary = "Registrar enfermedad", description = "Agrega una nueva enfermedad al catálogo")
    @PostMapping
    public ResponseEntity<EnfermedadResponseDTO> create(@RequestBody EnfermedadRequestDTO request) {
        return new ResponseEntity<>(enfermedadService.saveEnfermedad(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar enfermedad", description = "Modifica los datos, severidad o síntomas de una enfermedad")
    @PutMapping("/{id}")
    public ResponseEntity<EnfermedadResponseDTO> update(@PathVariable Integer id, @RequestBody EnfermedadRequestDTO request) {
        return ResponseEntity.ok(enfermedadService.updateEnfermedad(id, request));
    }

    @Operation(summary = "Eliminar enfermedad", description = "Borra una enfermedad del catálogo")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        enfermedadService.deleteEnfermedad(id);
        return ResponseEntity.noContent().build();
    }
}