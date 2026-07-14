package com.ps.comercializacion.service;

import com.ps.comercializacion.client.GanadoClient;
import com.ps.comercializacion.dto.ComercializacionRequestDTO;
import com.ps.comercializacion.dto.ComercializacionResponseDTO;
import com.ps.comercializacion.model.Comercializacion;
import com.ps.comercializacion.repository.ComercializacionRepository;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ComercializacionService {

    @Autowired
    private ComercializacionRepository comercializacionRepository;

    @Autowired
    private GanadoClient ganadoClient;

    @Transactional(readOnly = true)
    public List<ComercializacionResponseDTO> getComercializaciones() {
        return comercializacionRepository.findAll().stream().map(this::convertToResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public ComercializacionResponseDTO getComercializacion(Integer id) {
        Comercializacion com = comercializacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transacción no encontrada. ID: " + id));
        return convertToResponseDTO(com);
    }

    @Transactional
    public ComercializacionResponseDTO saveComercializacion(ComercializacionRequestDTO request) {
        if (comercializacionRepository.existsByCodigoTransaccion(request.getCodigoTransaccion())) {
            throw new IllegalArgumentException("El código de transacción ya existe.");
        }
        validarGanado(request.getGanadoId());

        Comercializacion com = convertToEntity(request);
        return convertToResponseDTO(comercializacionRepository.save(com));
    }

    @Transactional
    public ComercializacionResponseDTO updateComercializacion(Integer id, ComercializacionRequestDTO request) {
        Comercializacion existing = comercializacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ID no encontrado: " + id));

        if (!existing.getCodigoTransaccion().equals(request.getCodigoTransaccion()) &&
                comercializacionRepository.existsByCodigoTransaccion(request.getCodigoTransaccion())) {
            throw new IllegalArgumentException("El código de transacción ya está en uso.");
        }

        validarGanado(request.getGanadoId());

        existing.setCodigoTransaccion(request.getCodigoTransaccion());
        existing.setFechaVenta(request.getFechaVenta());
        existing.setMontoTotal(request.getMontoTotal());
        existing.setComprador(request.getComprador());
        existing.setGanadoId(request.getGanadoId());

        return convertToResponseDTO(comercializacionRepository.save(existing));
    }

    @Transactional
    public void deleteComercializacion(Integer id) {
        if (!comercializacionRepository.existsById(id)) throw new EntityNotFoundException("ID no encontrado");
        comercializacionRepository.deleteById(id);
    }

    private void validarGanado(Integer ganadoId) {
        try { ganadoClient.obtenerGanadoPorId(ganadoId); }
        catch (FeignException.NotFound e) { throw new IllegalArgumentException("El ganado ID " + ganadoId + " no existe."); }
        catch (FeignException e) { throw new RuntimeException("Error en MS Ganado: " + e.getMessage()); }
    }

    private ComercializacionResponseDTO convertToResponseDTO(Comercializacion entity) {
        ComercializacionResponseDTO dto = new ComercializacionResponseDTO();
        dto.setId(entity.getId());
        dto.setCodigoTransaccion(entity.getCodigoTransaccion());
        dto.setFechaVenta(entity.getFechaVenta());
        dto.setMontoTotal(entity.getMontoTotal());
        dto.setComprador(entity.getComprador());
        dto.setGanadoId(entity.getGanadoId());
        return dto;
    }

    private Comercializacion convertToEntity(ComercializacionRequestDTO dto) {
        Comercializacion entity = new Comercializacion();
        entity.setCodigoTransaccion(dto.getCodigoTransaccion());
        entity.setFechaVenta(dto.getFechaVenta());
        entity.setMontoTotal(dto.getMontoTotal());
        entity.setComprador(dto.getComprador());
        entity.setGanadoId(dto.getGanadoId());
        return entity;
    }
}