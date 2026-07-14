package com.ps.citasveterinarias.service;

import com.ps.citasveterinarias.client.GanadoClient;
import com.ps.citasveterinarias.client.VeterinarioClient;
import com.ps.citasveterinarias.dto.CitaVeterinariaRequestDTO;
import com.ps.citasveterinarias.dto.CitaVeterinariaResponseDTO;
import com.ps.citasveterinarias.model.CitaVeterinaria;
import com.ps.citasveterinarias.repository.CitaVeterinariaRepository;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CitaVeterinariaService {

    @Autowired
    private CitaVeterinariaRepository citaRepository;

    @Autowired
    private GanadoClient ganadoClient;

    @Autowired
    private VeterinarioClient veterinarioClient;

    @Transactional(readOnly = true)
    public List<CitaVeterinariaResponseDTO> getCitas() {
        return citaRepository.findAll().stream().map(this::convertToResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public CitaVeterinariaResponseDTO getCita(Integer id) {
        CitaVeterinaria cita = citaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cita no encontrada. ID: " + id));
        return convertToResponseDTO(cita);
    }

    @Transactional
    public CitaVeterinariaResponseDTO saveCita(CitaVeterinariaRequestDTO request) {
        validarGanado(request.getGanadoId());
        validarVeterinario(request.getVeterinarioId());

        CitaVeterinaria cita = convertToEntity(request);
        return convertToResponseDTO(citaRepository.save(cita));
    }

    @Transactional
    public CitaVeterinariaResponseDTO updateCita(Integer id, CitaVeterinariaRequestDTO request) {
        CitaVeterinaria existing = citaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ID no encontrado: " + id));

        validarGanado(request.getGanadoId());
        validarVeterinario(request.getVeterinarioId());

        existing.setFechaCita(request.getFechaCita());
        existing.setMotivo(request.getMotivo());
        existing.setDiagnostico(request.getDiagnostico());
        existing.setGanadoId(request.getGanadoId());
        existing.setVeterinarioId(request.getVeterinarioId());

        return convertToResponseDTO(citaRepository.save(existing));
    }

    @Transactional
    public void deleteCita(Integer id) {
        if (!citaRepository.existsById(id)) throw new EntityNotFoundException("ID no encontrado: " + id);
        citaRepository.deleteById(id);
    }

    private void validarGanado(Integer ganadoId) {
        try { ganadoClient.obtenerGanadoPorId(ganadoId); }
        catch (FeignException.NotFound e) { throw new IllegalArgumentException("El ganado ID " + ganadoId + " no existe."); }
        catch (FeignException e) { throw new RuntimeException("Error en MS Ganado: " + e.getMessage()); }
    }

    private void validarVeterinario(Integer veterinarioId) {
        try { veterinarioClient.obtenerVeterinarioPorId(veterinarioId); }
        catch (FeignException.NotFound e) { throw new IllegalArgumentException("El veterinario ID " + veterinarioId + " no existe."); }
        catch (FeignException e) { throw new RuntimeException("Error en MS Veterinarios: " + e.getMessage()); }
    }

    private CitaVeterinariaResponseDTO convertToResponseDTO(CitaVeterinaria entity) {
        CitaVeterinariaResponseDTO dto = new CitaVeterinariaResponseDTO();
        dto.setId(entity.getId());
        dto.setFechaCita(entity.getFechaCita());
        dto.setMotivo(entity.getMotivo());
        dto.setDiagnostico(entity.getDiagnostico());
        dto.setGanadoId(entity.getGanadoId());
        dto.setVeterinarioId(entity.getVeterinarioId());
        return dto;
    }

    private CitaVeterinaria convertToEntity(CitaVeterinariaRequestDTO dto) {
        CitaVeterinaria entity = new CitaVeterinaria();
        entity.setFechaCita(dto.getFechaCita());
        entity.setMotivo(dto.getMotivo());
        entity.setDiagnostico(dto.getDiagnostico());
        entity.setGanadoId(dto.getGanadoId());
        entity.setVeterinarioId(dto.getVeterinarioId());
        return entity;
    }
}