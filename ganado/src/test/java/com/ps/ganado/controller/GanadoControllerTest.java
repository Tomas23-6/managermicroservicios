package com.ps.ganado.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ps.ganado.dto.GanadoRequestDTO;
import com.ps.ganado.dto.GanadoResponseDTO;
import com.ps.ganado.service.GanadoService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(GanadoController.class)
class GanadoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // Usamos @MockBean para simular la capa de servicio y aislar el controlador
    @MockitoBean
    private GanadoService ganadoService;

    @Test
    @DisplayName("CP-03: Endpoint POST - Respuesta HTTP 201 Created")
    void cp03_crearGanado_Retorna201() throws Exception {
        // 1. Arrange (Preparar datos)
        GanadoRequestDTO request = new GanadoRequestDTO();
        request.setDiio("CL-987654");
        request.setEspecie("Bovino");
        request.setRaza("Angus");
        request.setPesoKilos(450.5);
        request.setPropiedadId(1);

        GanadoResponseDTO response = new GanadoResponseDTO();
        response.setId(1);
        response.setDiio("CL-987654");
        response.setEspecie("Bovino");
        response.setRaza("Angus");
        response.setPesoKilos(450.5);
        response.setPropiedadId(1);

        // Simulamos el comportamiento exitoso del servicio
        Mockito.when(ganadoService.saveGanado(any(GanadoRequestDTO.class))).thenReturn(response);

        // 2 & 3. Act & Assert (Ejecutar petición HTTP simulada y verificar)
        mockMvc.perform(post("/api/v1/ganado")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.diio").value("CL-987654"));
    }

    @Test
    @DisplayName("CP-04: Manejo Global de Errores - HTTP 400 Bad Request")
    void cp04_crearGanado_ConDiioDuplicado_Retorna400() throws Exception {
        // 1. Arrange (Preparar datos)
        GanadoRequestDTO request = new GanadoRequestDTO();
        request.setDiio("DIIO-DUPLICADO");
        request.setPropiedadId(1);

        // Simulamos que el servicio lanza nuestra regla de negocio
        Mockito.when(ganadoService.saveGanado(any(GanadoRequestDTO.class)))
                .thenThrow(new IllegalArgumentException("El DIIO ya está registrado en el sistema."));

        // 2 & 3. Act & Assert (Ejecutar y validar la respuesta del @ControllerAdvice)
        mockMvc.perform(post("/api/v1/ganado")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("El DIIO ya está registrado en el sistema."))
                .andExpect(jsonPath("$.path").value("/api/v1/ganado"));
    }
}