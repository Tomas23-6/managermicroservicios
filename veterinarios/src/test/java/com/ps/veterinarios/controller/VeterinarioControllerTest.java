package com.ps.veterinarios.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ps.veterinarios.dto.VeterinarioRequestDTO;
import com.ps.veterinarios.dto.VeterinarioResponseDTO;
import com.ps.veterinarios.service.VeterinarioService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(VeterinarioController.class)
public class VeterinarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private VeterinarioService veterinarioService;

    @Test
    @DisplayName("Endpoint POST - Respuesta HTTP 201 Created al guardar veterinario")
    void registrarVeterinarioRetorna201() throws Exception {
        // Arrange
        VeterinarioRequestDTO requestDTO = new VeterinarioRequestDTO();
        requestDTO.setNombre("Dr. John Doe");
        requestDTO.setLicenciaProfesional("LIC-12345");
        requestDTO.setEspecialidad("Equinos");

        VeterinarioResponseDTO responseDTO = new VeterinarioResponseDTO();
        responseDTO.setId(1);
        responseDTO.setNombre(requestDTO.getNombre());
        responseDTO.setLicenciaProfesional(requestDTO.getLicenciaProfesional());
        responseDTO.setEspecialidad(requestDTO.getEspecialidad());

        when(veterinarioService.saveVeterinario(any(VeterinarioRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/veterinarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Dr. John Doe"))
                .andExpect(jsonPath("$.licenciaProfesional").value("LIC-12345"));
    }

    @Test
    @DisplayName("Manejo Global de Errores - HTTP 400 Bad Request por licencia duplicada")
    void registrarVeterinarioRetorna400() throws Exception {

        VeterinarioRequestDTO requestDTO = new VeterinarioRequestDTO();
        requestDTO.setLicenciaProfesional("LIC-DUPLICADA");

        when(veterinarioService.saveVeterinario(any(VeterinarioRequestDTO.class)))
                .thenThrow(new IllegalArgumentException("La licencia profesional 'LIC-DUPLICADA' ya está registrada."));

        mockMvc.perform(post("/api/v1/veterinarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }
}