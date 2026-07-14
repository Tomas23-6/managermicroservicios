package com.ps.vacunasvitaminas.controller;

import com.ps.vacunasvitaminas.dto.VacunaVitaminaRequestDTO;
import com.ps.vacunasvitaminas.dto.VacunaVitaminaResponseDTO;
import com.ps.vacunasvitaminas.service.VacunaVitaminaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vacunasvitaminas")
@Tag(name = "Vacunas y Vitaminas", description = "API para el control del inventario de insumos médicos")
public class VacunaVitaminaController {

    @Autowired
    private VacunaVitaminaService vacunaVitaminaService;

    @Operation(summary = "Listar insumos", description = "Obtiene todos las vacunas y vitaminas disponibles")
    @GetMapping
    public ResponseEntity<List<VacunaVitaminaResponseDTO>> getAll() {
        return ResponseEntity.ok(vacunaVitaminaService.getVacunas());
    }

    @Operation(summary = "Obtener insumo por ID", description = "Busca las especificaciones de una vacuna o vitamina particular")
    @GetMapping("/{id}")
    public ResponseEntity<VacunaVitaminaResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(vacunaVitaminaService.getVacuna(id));
    }

    @Operation(summary = "Registrar insumo", description = "Crea un nuevo registro de vacuna o vitamina")
    @PostMapping
    public ResponseEntity<VacunaVitaminaResponseDTO> create(@RequestBody VacunaVitaminaRequestDTO request) {
        return new ResponseEntity<>(vacunaVitaminaService.saveVacuna(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar insumo", description = "Modifica dosis, laboratorio o días de carencia de un insumo")
    @PutMapping("/{id}")
    public ResponseEntity<VacunaVitaminaResponseDTO> update(@PathVariable Integer id, @RequestBody VacunaVitaminaRequestDTO request) {
        return ResponseEntity.ok(vacunaVitaminaService.updateVacuna(id, request));
    }

    @Operation(summary = "Eliminar insumo", description = "Elimina un insumo médico del sistema")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        vacunaVitaminaService.deleteVacuna(id);
        return ResponseEntity.noContent().build();
    }
}