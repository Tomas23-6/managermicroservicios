package com.ps.veterinarios.controller;

import com.ps.veterinarios.dto.VeterinarioRequestDTO;
import com.ps.veterinarios.dto.VeterinarioResponseDTO;
import com.ps.veterinarios.service.VeterinarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/veterinarios")
@Tag(name = "Veterinarios", description = "API para la gestión del personal veterinario")
public class VeterinarioController {

    @Autowired
    private VeterinarioService veterinarioService;

    @Operation(summary = "Listar veterinarios", description = "Obtiene todos los profesionales veterinarios registrados")
    @GetMapping
    public ResponseEntity<List<VeterinarioResponseDTO>> getAll() {
        return ResponseEntity.ok(veterinarioService.getVeterinarios());
    }

    @Operation(summary = "Obtener veterinario por ID", description = "Retorna los detalles de un veterinario específico")
    @GetMapping("/{id}")
    public ResponseEntity<VeterinarioResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(veterinarioService.getVeterinario(id));
    }

    @Operation(summary = "Registrar veterinario", description = "Añade un nuevo profesional al sistema")
    @PostMapping
    public ResponseEntity<VeterinarioResponseDTO> create(@RequestBody VeterinarioRequestDTO request) {
        return new ResponseEntity<>(veterinarioService.saveVeterinario(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar veterinario", description = "Modifica los datos o especialidad de un veterinario")
    @PutMapping("/{id}")
    public ResponseEntity<VeterinarioResponseDTO> update(@PathVariable Integer id, @RequestBody VeterinarioRequestDTO request) {
        return ResponseEntity.ok(veterinarioService.updateVeterinario(id, request));
    }

    @Operation(summary = "Eliminar veterinario", description = "Da de baja a un veterinario del sistema")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        veterinarioService.deleteVeterinario(id);
        return ResponseEntity.noContent().build();
    }
}