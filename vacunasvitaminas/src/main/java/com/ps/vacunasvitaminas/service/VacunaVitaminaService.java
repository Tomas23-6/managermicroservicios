package com.ps.vacunasvitaminas.service;

import com.ps.vacunasvitaminas.dto.VacunaVitaminaRequestDTO;
import com.ps.vacunasvitaminas.dto.VacunaVitaminaResponseDTO;
import com.ps.vacunasvitaminas.model.VacunaVitamina;
import com.ps.vacunasvitaminas.repository.VacunaVitaminaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VacunaVitaminaService {

    @Autowired
    private VacunaVitaminaRepository vacunaRepository;

    @Transactional(readOnly = true)
    public List<VacunaVitaminaResponseDTO> getVacunas() {
        return vacunaRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public VacunaVitaminaResponseDTO getVacuna(Integer id) {
        VacunaVitamina vacuna = vacunaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Insumo no encontrado con el ID: " + id));
        return convertToResponseDTO(vacuna);
    }

    @Transactional
    public VacunaVitaminaResponseDTO saveVacuna(VacunaVitaminaRequestDTO request) {
        // Validamos que no exista una vacuna/vitamina con el mismo nombre
        if (vacunaRepository.existsByNombre(request.getNombre())) {
            throw new IllegalArgumentException("El insumo con nombre '" + request.getNombre() + "' ya está registrado.");
        }

        VacunaVitamina vacuna = convertToEntity(request);
        VacunaVitamina saved = vacunaRepository.save(vacuna);
        return convertToResponseDTO(saved);
    }

    @Transactional
    public VacunaVitaminaResponseDTO updateVacuna(Integer id, VacunaVitaminaRequestDTO request) {
        VacunaVitamina existingVacuna = vacunaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se puede actualizar. ID no encontrado: " + id));

        // Validación en caso de que cambie el nombre a uno ya existente
        if (!existingVacuna.getNombre().equals(request.getNombre()) && vacunaRepository.existsByNombre(request.getNombre())) {
            throw new IllegalArgumentException("El nombre '" + request.getNombre() + "' ya está en uso por otro insumo.");
        }

        existingVacuna.setNombre(request.getNombre());
        existingVacuna.setTipo(request.getTipo());
        existingVacuna.setLaboratorio(request.getLaboratorio());
        existingVacuna.setDosisMl(request.getDosisMl());
        existingVacuna.setDiasCarencia(request.getDiasCarencia());

        VacunaVitamina updated = vacunaRepository.save(existingVacuna);
        return convertToResponseDTO(updated);
    }

    @Transactional
    public void deleteVacuna(Integer id) {
        if (!vacunaRepository.existsById(id)) {
            throw new EntityNotFoundException("No se puede eliminar. ID no encontrado: " + id);
        }
        vacunaRepository.deleteById(id);
    }

    // Métodos de Mapeo
    private VacunaVitaminaResponseDTO convertToResponseDTO(VacunaVitamina entity) {
        VacunaVitaminaResponseDTO dto = new VacunaVitaminaResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setTipo(entity.getTipo());
        dto.setLaboratorio(entity.getLaboratorio());
        dto.setDosisMl(entity.getDosisMl());
        dto.setDiasCarencia(entity.getDiasCarencia());
        return dto;
    }

    private VacunaVitamina convertToEntity(VacunaVitaminaRequestDTO dto) {
        VacunaVitamina entity = new VacunaVitamina();
        entity.setNombre(dto.getNombre());
        entity.setTipo(dto.getTipo());
        entity.setLaboratorio(dto.getLaboratorio());
        entity.setDosisMl(dto.getDosisMl());
        entity.setDiasCarencia(dto.getDiasCarencia());
        return entity;
    }
}