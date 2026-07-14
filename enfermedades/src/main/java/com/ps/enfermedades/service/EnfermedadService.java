package com.ps.enfermedades.service;

import com.ps.enfermedades.dto.EnfermedadRequestDTO;
import com.ps.enfermedades.dto.EnfermedadResponseDTO;
import com.ps.enfermedades.model.Enfermedad;
import com.ps.enfermedades.repository.EnfermedadRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EnfermedadService {

    @Autowired
    private EnfermedadRepository enfermedadRepository;

    @Transactional(readOnly = true)
    public List<EnfermedadResponseDTO> getEnfermedades() {
        return enfermedadRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public EnfermedadResponseDTO getEnfermedad(Integer id) {
        Enfermedad enfermedad = enfermedadRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Enfermedad no encontrada con el ID: " + id));
        return convertToResponseDTO(enfermedad);
    }

    @Transactional
    public EnfermedadResponseDTO saveEnfermedad(EnfermedadRequestDTO request) {
        // Validamos que el nombre de la enfermedad no exista ya en la base de datos
        if (enfermedadRepository.existsByNombre(request.getNombre())) {
            throw new IllegalArgumentException("La enfermedad '" + request.getNombre() + "' ya está registrada.");
        }

        Enfermedad enfermedad = convertToEntity(request);
        Enfermedad saved = enfermedadRepository.save(enfermedad);
        return convertToResponseDTO(saved);
    }

    @Transactional
    public EnfermedadResponseDTO updateEnfermedad(Integer id, EnfermedadRequestDTO request) {
        Enfermedad existingEnfermedad = enfermedadRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se puede actualizar. ID no encontrado: " + id));

        if (!existingEnfermedad.getNombre().equalsIgnoreCase(request.getNombre()) &&
                enfermedadRepository.existsByNombre(request.getNombre())) {
            throw new IllegalArgumentException("La enfermedad '" + request.getNombre() + "' ya está registrada con otro ID.");
        }

        existingEnfermedad.setNombre(request.getNombre());
        existingEnfermedad.setSintomasPrincipales(request.getSintomasPrincipales());
        existingEnfermedad.setSeveridadBase(request.getSeveridadBase());
        existingEnfermedad.setEsContagiosa(request.getEsContagiosa());

        Enfermedad updated = enfermedadRepository.save(existingEnfermedad);
        return convertToResponseDTO(updated);
    }

    @Transactional
    public void deleteEnfermedad(Integer id) {
        if (!enfermedadRepository.existsById(id)) {
            throw new EntityNotFoundException("No se puede eliminar. ID no encontrado: " + id);
        }
        enfermedadRepository.deleteById(id);
    }

    // Métodos de Mapeo
    private EnfermedadResponseDTO convertToResponseDTO(Enfermedad entity) {
        EnfermedadResponseDTO dto = new EnfermedadResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setSintomasPrincipales(entity.getSintomasPrincipales());
        dto.setSeveridadBase(entity.getSeveridadBase());
        dto.setEsContagiosa(entity.getEsContagiosa());
        return dto;
    }

    private Enfermedad convertToEntity(EnfermedadRequestDTO dto) {
        Enfermedad entity = new Enfermedad();
        entity.setNombre(dto.getNombre());
        entity.setSintomasPrincipales(dto.getSintomasPrincipales());
        entity.setSeveridadBase(dto.getSeveridadBase());
        entity.setEsContagiosa(dto.getEsContagiosa());
        return entity;
    }
}