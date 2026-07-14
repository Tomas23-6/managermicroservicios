package com.ps.propiedades.controller;

import com.ps.propiedades.dto.PropiedadRequestDTO;
import com.ps.propiedades.dto.PropiedadResponseDTO;
import com.ps.propiedades.service.PropiedadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/propiedades")
@Tag(name = "Propiedades", description = "API para la gestión de propiedades y haciendas")
public class PropiedadController {

    @Autowired
    private PropiedadService propiedadService;

    @Operation(summary = "Listar propiedades", description = "Obtiene una lista de todas las propiedades registradas")
    @GetMapping
    public ResponseEntity<List<PropiedadResponseDTO>> getAll() {
        return ResponseEntity.ok(propiedadService.getPropiedades());
    }

    @Operation(summary = "Obtener propiedad por ID", description = "Busca y retorna una propiedad específica")
    @GetMapping("/{id}")
    public ResponseEntity<PropiedadResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(propiedadService.getPropiedad(id));
    }

    @Operation(summary = "Crear propiedad", description = "Registra una nueva propiedad validando la existencia del productor")
    @PostMapping
    public ResponseEntity<PropiedadResponseDTO> create(@RequestBody PropiedadRequestDTO request) {
        return new ResponseEntity<>(propiedadService.savePropiedad(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar propiedad", description = "Modifica los datos de una propiedad existente")
    @PutMapping("/{id}")
    public ResponseEntity<PropiedadResponseDTO> update(@PathVariable Integer id, @RequestBody PropiedadRequestDTO request) {
        return ResponseEntity.ok(propiedadService.updatePropiedad(id, request));
    }

    @Operation(summary = "Eliminar propiedad", description = "Elimina una propiedad del sistema mediante su ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        propiedadService.deletePropiedad(id);
        return ResponseEntity.noContent().build();
    }
}