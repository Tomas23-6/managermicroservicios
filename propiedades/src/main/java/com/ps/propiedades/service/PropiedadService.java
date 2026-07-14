package com.ps.propiedades.service;

import com.ps.propiedades.client.ProductorClient;
import com.ps.propiedades.dto.PropiedadRequestDTO;
import com.ps.propiedades.dto.PropiedadResponseDTO;
import com.ps.propiedades.model.Propiedad;
import com.ps.propiedades.repository.PropiedadRepository;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PropiedadService {

    @Autowired
    private PropiedadRepository propiedadRepository;

    @Autowired
    private ProductorClient productorClient;

    @Transactional(readOnly = true)
    public List<PropiedadResponseDTO> getPropiedades() {
        return propiedadRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public PropiedadResponseDTO getPropiedad(Integer id) {
        Propiedad propiedad = propiedadRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Propiedad no encontrada con el ID: " + id));
        return convertToResponseDTO(propiedad);
    }

    @Transactional
    public PropiedadResponseDTO savePropiedad(PropiedadRequestDTO request) {
        if (propiedadRepository.existsByRolAvaluo(request.getRolAvaluo())) {
            throw new IllegalArgumentException("El Rol de Avalúo '" + request.getRolAvaluo() + "' ya está registrado en el sistema.");
        }

        validarProductor(request.getProductorId());

        Propiedad propiedad = convertToEntity(request);
        Propiedad saved = propiedadRepository.save(propiedad);
        return convertToResponseDTO(saved);
    }

    @Transactional
    public PropiedadResponseDTO updatePropiedad(Integer id, PropiedadRequestDTO request) {
        Propiedad existingPropiedad = propiedadRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se puede actualizar. ID no encontrado: " + id));

        if (!existingPropiedad.getRolAvaluo().equals(request.getRolAvaluo()) && propiedadRepository.existsByRolAvaluo(request.getRolAvaluo())) {
            throw new IllegalArgumentException("El Rol de Avalúo '" + request.getRolAvaluo() + "' ya está en uso por otra propiedad.");
        }

        validarProductor(request.getProductorId());

        existingPropiedad.setNombre(request.getNombre());
        existingPropiedad.setRolAvaluo(request.getRolAvaluo());
        existingPropiedad.setHectareas(request.getHectareas());
        existingPropiedad.setComuna(request.getComuna());
        existingPropiedad.setProductorId(request.getProductorId());

        Propiedad updated = propiedadRepository.save(existingPropiedad);
        return convertToResponseDTO(updated);
    }

    @Transactional
    public void deletePropiedad(Integer id) {
        if (!propiedadRepository.existsById(id)) {
            throw new EntityNotFoundException("No se puede eliminar. ID no encontrado: " + id);
        }
        propiedadRepository.deleteById(id);
    }


    private void validarProductor(Integer productorId) {
        try {
            productorClient.obtenerProductorPorId(productorId);
        } catch (FeignException.NotFound e) {
            throw new IllegalArgumentException("Error: El productor con ID " + productorId + " no existe en el sistema.");
        } catch (FeignException e) {
            throw new RuntimeException("Error de comunicación con el servicio de Productores: " + e.getMessage());
        }
    }

    // Métodos de Mapeo
    private PropiedadResponseDTO convertToResponseDTO(Propiedad entity) {
        PropiedadResponseDTO dto = new PropiedadResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setRolAvaluo(entity.getRolAvaluo());
        dto.setHectareas(entity.getHectareas());
        dto.setComuna(entity.getComuna());
        dto.setProductorId(entity.getProductorId());
        return dto;
    }

    private Propiedad convertToEntity(PropiedadRequestDTO dto) {
        Propiedad entity = new Propiedad();
        entity.setNombre(dto.getNombre());
        entity.setRolAvaluo(dto.getRolAvaluo());
        entity.setHectareas(dto.getHectareas());
        entity.setComuna(dto.getComuna());
        entity.setProductorId(dto.getProductorId());
        return entity;
    }
}