package com.ps.productores.service;

import com.ps.productores.dto.ProductorRequestDTO;
import com.ps.productores.dto.ProductorResponseDTO;
import com.ps.productores.model.Productor;
import com.ps.productores.repository.ProductorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductorService {

    @Autowired
    private ProductorRepository productorRepository;

    @Transactional(readOnly = true)
    public List<ProductorResponseDTO> getProductores() {
        return productorRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductorResponseDTO getProductor(Integer id) {
        Productor productor = productorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Productor no encontrado con el ID: " + id));
        return convertToResponseDTO(productor);
    }

    @Transactional
    public ProductorResponseDTO saveProductor(ProductorRequestDTO request) {
        // Validamos que el RUT no esté duplicado
        if (productorRepository.existsByRut(request.getRut())) {
            throw new IllegalArgumentException("El RUT '" + request.getRut() + "' ya está registrado en el sistema.");
        }

        Productor productor = convertToEntity(request);
        Productor saved = productorRepository.save(productor);
        return convertToResponseDTO(saved);
    }

    @Transactional
    public ProductorResponseDTO updateProductor(Integer id, ProductorRequestDTO request) {
        Productor existingProductor = productorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se puede actualizar. ID no encontrado: " + id));

        // Si intenta cambiar el RUT y el nuevo RUT ya pertenece a otro productor
        if (!existingProductor.getRut().equals(request.getRut()) && productorRepository.existsByRut(request.getRut())) {
            throw new IllegalArgumentException("El RUT '" + request.getRut() + "' ya está en uso por otro productor.");
        }

        existingProductor.setNombre(request.getNombre());
        existingProductor.setRut(request.getRut());
        existingProductor.setEmail(request.getEmail());
        existingProductor.setTelefono(request.getTelefono());
        existingProductor.setClasificacion(request.getClasificacion());

        Productor updated = productorRepository.save(existingProductor);
        return convertToResponseDTO(updated);
    }

    @Transactional
    public void deleteProductor(Integer id) {
        if (!productorRepository.existsById(id)) {
            throw new EntityNotFoundException("No se puede eliminar. ID no encontrado: " + id);
        }
        productorRepository.deleteById(id);
    }

    // Métodos de Mapeo
    private ProductorResponseDTO convertToResponseDTO(Productor entity) {
        ProductorResponseDTO dto = new ProductorResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setRut(entity.getRut());
        dto.setEmail(entity.getEmail());
        dto.setTelefono(entity.getTelefono());
        dto.setClasificacion(entity.getClasificacion());
        return dto;
    }

    private Productor convertToEntity(ProductorRequestDTO dto) {
        Productor entity = new Productor();
        entity.setNombre(dto.getNombre());
        entity.setRut(dto.getRut());
        entity.setEmail(dto.getEmail());
        entity.setTelefono(dto.getTelefono());
        entity.setClasificacion(dto.getClasificacion());
        return entity;
    }
}