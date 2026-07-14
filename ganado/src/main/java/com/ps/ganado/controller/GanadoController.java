package com.ps.ganado.controller;

import com.ps.ganado.dto.GanadoRequestDTO;
import com.ps.ganado.dto.GanadoResponseDTO;
import com.ps.ganado.service.GanadoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ganado")
@Tag(name = "Ganado", description = "API para el registro y control de animales")
public class GanadoController {

    @Autowired
    private GanadoService ganadoService;

    @Operation(summary = "Listar ganado", description = "Obtiene todos los animales registrados")
    @GetMapping
    public ResponseEntity<List<GanadoResponseDTO>> getAll() {
        return ResponseEntity.ok(ganadoService.getGanados());
    }

    @Operation(summary = "Obtener ganado por ID", description = "Busca un animal por su identificador único")
    @GetMapping("/{id}")
    public ResponseEntity<GanadoResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ganadoService.getGanado(id));
    }

    @Operation(summary = "Registrar ganado", description = "Crea un nuevo registro validando que la propiedad exista")
    @PostMapping
    public ResponseEntity<GanadoResponseDTO> create(@RequestBody GanadoRequestDTO request) {
        return new ResponseEntity<>(ganadoService.saveGanado(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar ganado", description = "Modifica los datos de un animal existente")
    @PutMapping("/{id}")
    public ResponseEntity<GanadoResponseDTO> update(@PathVariable Integer id, @RequestBody GanadoRequestDTO request) {
        return ResponseEntity.ok(ganadoService.updateGanado(id, request));
    }

    @Operation(summary = "Eliminar ganado", description = "Elimina un animal del registro")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        ganadoService.deleteGanado(id);
        return ResponseEntity.noContent().build();
    }
}