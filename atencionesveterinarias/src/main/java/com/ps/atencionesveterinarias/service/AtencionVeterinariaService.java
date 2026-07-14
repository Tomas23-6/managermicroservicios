package com.ps.atencionesveterinarias.service;

import com.ps.atencionesveterinarias.client.GanadoClient;
import com.ps.atencionesveterinarias.client.VacunasVitaminasClient;
import com.ps.atencionesveterinarias.client.VacunasVitaminasClient;
import com.ps.atencionesveterinarias.dto.AtencionRequestDTO;
import com.ps.atencionesveterinarias.dto.AtencionResponseDTO;
import com.ps.atencionesveterinarias.model.AtencionVeterinaria;
import com.ps.atencionesveterinarias.repository.AtencionVeterinariaRepository;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AtencionVeterinariaService {

    @Autowired
    private AtencionVeterinariaRepository atencionRepository;

    @Autowired
    private GanadoClient ganadoClient;

    @Autowired
    private VacunasVitaminasClient vacunaClient;

    @Transactional(readOnly = true)
    public List<AtencionResponseDTO> getAtenciones() {
        return atencionRepository.findAll().stream().map(this::convertToResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public AtencionResponseDTO getAtencion(Integer id) {
        AtencionVeterinaria atencion = atencionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Atención no encontrada. ID: " + id));
        return convertToResponseDTO(atencion);
    }

    @Transactional
    public AtencionResponseDTO saveAtencion(AtencionRequestDTO request) {
        validarGanado(request.getGanadoId());
        validarVacuna(request.getVacunaVitaminaId());

        AtencionVeterinaria atencion = convertToEntity(request);
        return convertToResponseDTO(atencionRepository.save(atencion));
    }

    @Transactional
    public AtencionResponseDTO updateAtencion(Integer id, AtencionRequestDTO request) {
        AtencionVeterinaria existing = atencionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ID no encontrado: " + id));

        validarGanado(request.getGanadoId());
        validarVacuna(request.getVacunaVitaminaId());

        existing.setFechaAplicacion(request.getFechaAplicacion());
        existing.setObservaciones(request.getObservaciones());
        existing.setGanadoId(request.getGanadoId());
        existing.setVacunaVitaminaId(request.getVacunaVitaminaId());

        return convertToResponseDTO(atencionRepository.save(existing));
    }

    @Transactional
    public void deleteAtencion(Integer id) {
        if (!atencionRepository.existsById(id)) throw new EntityNotFoundException("ID no encontrado: " + id);
        atencionRepository.deleteById(id);
    }

    private void validarGanado(Integer ganadoId) {
        try { ganadoClient.obtenerGanadoPorId(ganadoId); }
        catch (FeignException.NotFound e) { throw new IllegalArgumentException("El ganado ID " + ganadoId + " no existe."); }
        catch (FeignException e) { throw new RuntimeException("Error en MS Ganado: " + e.getMessage()); }
    }

    private void validarVacuna(Integer vacunaId) {
        try { vacunaClient.obtenerVacunaVitaminaPorId(vacunaId); }
        catch (FeignException.NotFound e) { throw new IllegalArgumentException("La vacuna/vitamina ID " + vacunaId + " no existe."); }
        catch (FeignException e) { throw new RuntimeException("Error en MS Vacunas: " + e.getMessage()); }
    }

    private AtencionResponseDTO convertToResponseDTO(AtencionVeterinaria entity) {
        AtencionResponseDTO dto = new AtencionResponseDTO();
        dto.setId(entity.getId());
        dto.setFechaAplicacion(entity.getFechaAplicacion());
        dto.setObservaciones(entity.getObservaciones());
        dto.setGanadoId(entity.getGanadoId());
        dto.setVacunaVitaminaId(entity.getVacunaVitaminaId());
        return dto;
    }

    private AtencionVeterinaria convertToEntity(AtencionRequestDTO dto) {
        AtencionVeterinaria entity = new AtencionVeterinaria();
        entity.setFechaAplicacion(dto.getFechaAplicacion());
        entity.setObservaciones(dto.getObservaciones());
        entity.setGanadoId(dto.getGanadoId());
        entity.setVacunaVitaminaId(dto.getVacunaVitaminaId());
        return entity;
    }
}