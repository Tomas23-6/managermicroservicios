package com.ps.veterinarios.service;

import com.ps.veterinarios.dto.VeterinarioRequestDTO;
import com.ps.veterinarios.dto.VeterinarioResponseDTO;
import com.ps.veterinarios.model.Veterinario;
import com.ps.veterinarios.repository.VeterinarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VeterinarioService {

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    @Transactional(readOnly = true)
    public List<VeterinarioResponseDTO> getVeterinarios() {
        return veterinarioRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public VeterinarioResponseDTO getVeterinario(Integer id) {
        Veterinario veterinario = veterinarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Veterinario no encontrado con el ID: " + id));
        return convertToResponseDTO(veterinario);
    }

    @Transactional
    public VeterinarioResponseDTO saveVeterinario(VeterinarioRequestDTO request) {
        // Validamos que no exista otro veterinario con la misma licencia
        if (veterinarioRepository.existsByLicenciaProfesional(request.getLicenciaProfesional())) {
            throw new IllegalArgumentException("La licencia profesional '" + request.getLicenciaProfesional() + "' ya está registrada.");
        }

        Veterinario veterinario = convertToEntity(request);
        Veterinario saved = veterinarioRepository.save(veterinario);
        return convertToResponseDTO(saved);
    }

    @Transactional
    public VeterinarioResponseDTO updateVeterinario(Integer id, VeterinarioRequestDTO request) {
        Veterinario existingVeterinario = veterinarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se puede actualizar. ID no encontrado: " + id));

        // Validación en caso de que cambie la licencia a una ya existente
        if (!existingVeterinario.getLicenciaProfesional().equals(request.getLicenciaProfesional()) &&
                veterinarioRepository.existsByLicenciaProfesional(request.getLicenciaProfesional())) {
            throw new IllegalArgumentException("La licencia profesional '" + request.getLicenciaProfesional() + "' ya está en uso por otro veterinario.");
        }

        existingVeterinario.setNombre(request.getNombre());
        existingVeterinario.setLicenciaProfesional(request.getLicenciaProfesional());
        existingVeterinario.setEspecialidad(request.getEspecialidad());
        existingVeterinario.setTelefono(request.getTelefono());

        Veterinario updated = veterinarioRepository.save(existingVeterinario);
        return convertToResponseDTO(updated);
    }

    @Transactional
    public void deleteVeterinario(Integer id) {
        if (!veterinarioRepository.existsById(id)) {
            throw new EntityNotFoundException("No se puede eliminar. ID no encontrado: " + id);
        }
        veterinarioRepository.deleteById(id);
    }

    // Métodos de Mapeo
    private VeterinarioResponseDTO convertToResponseDTO(Veterinario entity) {
        VeterinarioResponseDTO dto = new VeterinarioResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setLicenciaProfesional(entity.getLicenciaProfesional());
        dto.setEspecialidad(entity.getEspecialidad());
        dto.setTelefono(entity.getTelefono());
        return dto;
    }

    private Veterinario convertToEntity(VeterinarioRequestDTO dto) {
        Veterinario entity = new Veterinario();
        entity.setNombre(dto.getNombre());
        entity.setLicenciaProfesional(dto.getLicenciaProfesional());
        entity.setEspecialidad(dto.getEspecialidad());
        entity.setTelefono(dto.getTelefono());
        return entity;
    }
}