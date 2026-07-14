package com.ps.notificaciones.service;

import com.ps.notificaciones.client.ProductorClient;
import com.ps.notificaciones.dto.NotificacionRequestDTO;
import com.ps.notificaciones.dto.NotificacionResponseDTO;
import com.ps.notificaciones.model.Notificacion;
import com.ps.notificaciones.repository.NotificacionRepository;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NotificacionService {

    @Autowired
    private NotificacionRepository notificacionRepository;

    @Autowired
    private ProductorClient productorClient;

    @Transactional(readOnly = true)
    public List<NotificacionResponseDTO> getNotificaciones() {
        return notificacionRepository.findAll().stream().map(this::convertToResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public NotificacionResponseDTO getNotificacion(Integer id) {
        Notificacion noti = notificacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Notificación no encontrada. ID: " + id));
        return convertToResponseDTO(noti);
    }

    @Transactional
    public NotificacionResponseDTO saveNotificacion(NotificacionRequestDTO request) {
        validarProductor(request.getProductorId());

        Notificacion noti = convertToEntity(request);
        if (noti.getEstado() == null) {
            noti.setEstado("PENDIENTE"); // Por defecto según tu BD
        }
        return convertToResponseDTO(notificacionRepository.save(noti));
    }

    @Transactional
    public NotificacionResponseDTO updateNotificacion(Integer id, NotificacionRequestDTO request) {
        Notificacion existing = notificacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ID no encontrado: " + id));

        validarProductor(request.getProductorId());

        existing.setMensaje(request.getMensaje());
        existing.setFechaEnvio(request.getFechaEnvio());
        existing.setEstado(request.getEstado());
        existing.setProductorId(request.getProductorId());

        return convertToResponseDTO(notificacionRepository.save(existing));
    }

    @Transactional
    public void deleteNotificacion(Integer id) {
        if (!notificacionRepository.existsById(id)) throw new EntityNotFoundException("ID no encontrado");
        notificacionRepository.deleteById(id);
    }

    private void validarProductor(Integer productorId) {
        try { productorClient.obtenerProductorPorId(productorId); }
        catch (FeignException.NotFound e) { throw new IllegalArgumentException("El productor ID " + productorId + " no existe."); }
        catch (FeignException e) { throw new RuntimeException("Error en MS Productores: " + e.getMessage()); }
    }

    private NotificacionResponseDTO convertToResponseDTO(Notificacion entity) {
        NotificacionResponseDTO dto = new NotificacionResponseDTO();
        dto.setId(entity.getId());
        dto.setMensaje(entity.getMensaje());
        dto.setFechaEnvio(entity.getFechaEnvio());
        dto.setEstado(entity.getEstado());
        dto.setProductorId(entity.getProductorId());
        return dto;
    }

    private Notificacion convertToEntity(NotificacionRequestDTO dto) {
        Notificacion entity = new Notificacion();
        entity.setMensaje(dto.getMensaje());
        entity.setFechaEnvio(dto.getFechaEnvio());
        entity.setEstado(dto.getEstado());
        entity.setProductorId(dto.getProductorId());
        return entity;
    }
}