package com.ps.comercializacion.controller;

import com.ps.comercializacion.dto.ComercializacionRequestDTO;
import com.ps.comercializacion.dto.ComercializacionResponseDTO;
import com.ps.comercializacion.service.ComercializacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/comercializaciones")
@Tag(name = "Comercialización", description = "API para gestionar la compra y venta de ganado")
public class ComercializacionController {

    @Autowired
    private ComercializacionService comercializacionService;

    @Operation(summary = "Listar transacciones", description = "Obtiene el registro de todas las ventas realizadas")
    @GetMapping
    public ResponseEntity<List<ComercializacionResponseDTO>> getAll() {
        return ResponseEntity.ok(comercializacionService.getComercializaciones());
    }

    @Operation(summary = "Obtener transacción por ID", description = "Retorna los detalles de una venta específica")
    @GetMapping("/{id}")
    public ResponseEntity<ComercializacionResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(comercializacionService.getComercializacion(id));
    }

    @Operation(summary = "Registrar venta", description = "Genera una nueva transacción comercial validando el animal")
    @PostMapping
    public ResponseEntity<ComercializacionResponseDTO> create(@RequestBody ComercializacionRequestDTO request) {
        return new ResponseEntity<>(comercializacionService.saveComercializacion(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar transacción", description = "Modifica los datos de una venta registrada")
    @PutMapping("/{id}")
    public ResponseEntity<ComercializacionResponseDTO> update(@PathVariable Integer id, @RequestBody ComercializacionRequestDTO request) {
        return ResponseEntity.ok(comercializacionService.updateComercializacion(id, request));
    }

    @Operation(summary = "Anular venta", description = "Elimina un registro de comercialización")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        comercializacionService.deleteComercializacion(id);
        return ResponseEntity.noContent().build();
    }
}