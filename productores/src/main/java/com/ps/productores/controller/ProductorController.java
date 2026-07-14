package com.ps.productores.controller;

import com.ps.productores.dto.ProductorRequestDTO;
import com.ps.productores.dto.ProductorResponseDTO;
import com.ps.productores.service.ProductorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productores")
@Tag(name = "Productores", description = "API para la gestión de productores ganaderos")
public class ProductorController {

    @Autowired
    private ProductorService productorService;

    @Operation(summary = "Listar productores", description = "Obtiene una lista de todos los productores registrados")
    @GetMapping
    public ResponseEntity<List<ProductorResponseDTO>> getAll() {
        return ResponseEntity.ok(productorService.getProductores());
    }

    @Operation(summary = "Obtener productor por ID", description = "Busca y retorna un productor específico por su ID")
    @GetMapping("/{id}")
    public ResponseEntity<ProductorResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(productorService.getProductor(id));
    }

    @Operation(summary = "Crear productor", description = "Registra un nuevo productor en el sistema")
    @PostMapping
    public ResponseEntity<ProductorResponseDTO> create(@RequestBody ProductorRequestDTO request) {
        return new ResponseEntity<>(productorService.saveProductor(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar productor", description = "Modifica los datos de un productor existente")
    @PutMapping("/{id}")
    public ResponseEntity<ProductorResponseDTO> update(@PathVariable Integer id, @RequestBody ProductorRequestDTO request) {
        return ResponseEntity.ok(productorService.updateProductor(id, request));
    }

    @Operation(summary = "Eliminar productor", description = "Elimina un productor del sistema")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        productorService.deleteProductor(id);
        return ResponseEntity.noContent().build();
    }
}