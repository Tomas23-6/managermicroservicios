package com.ps.ganado.service;

import com.ps.ganado.client.PropiedadClient;
import com.ps.ganado.dto.GanadoRequestDTO;
import com.ps.ganado.dto.GanadoResponseDTO;
import com.ps.ganado.model.Ganado;
import com.ps.ganado.repository.GanadoRepository;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GanadoService {

    @Autowired
    private GanadoRepository ganadoRepository;

    @Autowired
    private PropiedadClient propiedadClient;

    @Transactional(readOnly = true)
    public List<GanadoResponseDTO> getGanados() {
        return ganadoRepository.findAll().stream().map(this::convertToResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public GanadoResponseDTO getGanado(Integer id) {
        Ganado ganado = ganadoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ganado no encontrado con el ID: " + id));
        return convertToResponseDTO(ganado);
    }

    @Transactional
    public GanadoResponseDTO saveGanado(GanadoRequestDTO request) {
        if (ganadoRepository.existsByDiio(request.getDiio())) {
            throw new IllegalArgumentException("El DIIO '" + request.getDiio() + "' ya está registrado.");
        }
        validarPropiedad(request.getPropiedadId());

        Ganado ganado = convertToEntity(request);
        return convertToResponseDTO(ganadoRepository.save(ganado));
    }

    @Transactional
    public GanadoResponseDTO updateGanado(Integer id, GanadoRequestDTO request) {
        Ganado existing = ganadoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ID no encontrado: " + id));

        if (!existing.getDiio().equals(request.getDiio()) && ganadoRepository.existsByDiio(request.getDiio())) {
            throw new IllegalArgumentException("El DIIO '" + request.getDiio() + "' ya está en uso.");
        }

        validarPropiedad(request.getPropiedadId());

        existing.setDiio(request.getDiio());
        existing.setEspecie(request.getEspecie());
        existing.setRaza(request.getRaza());
        existing.setPesoKilos(request.getPesoKilos());
        existing.setPropiedadId(request.getPropiedadId());

        return convertToResponseDTO(ganadoRepository.save(existing));
    }

    @Transactional
    public void deleteGanado(Integer id) {
        if (!ganadoRepository.existsById(id)) throw new EntityNotFoundException("ID no encontrado: " + id);
        ganadoRepository.deleteById(id);
    }

    private void validarPropiedad(Integer propiedadId) {
        try {
            propiedadClient.obtenerPropiedadPorId(propiedadId);
        } catch (FeignException.NotFound e) {
            throw new IllegalArgumentException("Error: La propiedad con ID " + propiedadId + " no existe.");
        } catch (FeignException e) {
            throw new RuntimeException("Error de comunicación con Propiedades: " + e.getMessage());
        }
    }

    private GanadoResponseDTO convertToResponseDTO(Ganado entity) {
        GanadoResponseDTO dto = new GanadoResponseDTO();
        dto.setId(entity.getId());
        dto.setDiio(entity.getDiio());
        dto.setEspecie(entity.getEspecie());
        dto.setRaza(entity.getRaza());
        dto.setPesoKilos(entity.getPesoKilos());
        dto.setPropiedadId(entity.getPropiedadId());
        return dto;
    }

    private Ganado convertToEntity(GanadoRequestDTO dto) {
        Ganado entity = new Ganado();
        entity.setDiio(dto.getDiio());
        entity.setEspecie(dto.getEspecie());
        entity.setRaza(dto.getRaza());
        entity.setPesoKilos(dto.getPesoKilos());
        entity.setPropiedadId(dto.getPropiedadId());
        return entity;
    }
}