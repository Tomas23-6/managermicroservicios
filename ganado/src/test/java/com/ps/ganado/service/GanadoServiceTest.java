package com.ps.ganado.service;

import com.ps.ganado.client.PropiedadClient;
import com.ps.ganado.dto.GanadoRequestDTO;
import com.ps.ganado.dto.GanadoResponseDTO;
import com.ps.ganado.model.Ganado;
import com.ps.ganado.repository.GanadoRepository;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GanadoServiceTest {

    @Mock
    private GanadoRepository ganadoRepository;

    @Mock
    private PropiedadClient propiedadClient;

    @InjectMocks
    private GanadoService ganadoService;

    private Faker faker;

    @BeforeEach
    void setUp() {
        // Inicializamos DataFaker para generar datos aleatorios
        faker = new Faker();
    }

    @Test
    @DisplayName("CP-01: Registro exitoso de Ganado validando con Feign")
    void cp01_registroExitosoGanado() {
        // 1. Preparar Datos de Entrada (Arrange)
        GanadoRequestDTO request = new GanadoRequestDTO();
        request.setDiio(faker.idNumber().valid());
        request.setEspecie("Bovino");
        request.setRaza(faker.animal().name());
        request.setPesoKilos(faker.number().randomDouble(2, 300, 800));
        request.setPropiedadId(1);

        Ganado ganadoGuardado = new Ganado();
        ganadoGuardado.setId(1);
        ganadoGuardado.setDiio(request.getDiio());
        ganadoGuardado.setEspecie(request.getEspecie());
        ganadoGuardado.setRaza(request.getRaza());
        ganadoGuardado.setPesoKilos(request.getPesoKilos());
        ganadoGuardado.setPropiedadId(request.getPropiedadId());

        // Simulamos que el DIIO no existe en BD
        when(ganadoRepository.existsByDiio(request.getDiio())).thenReturn(false);
        // Simulamos que el cliente Feign NO lanza error (la propiedad existe)
        when(propiedadClient.obtenerPropiedadPorId(anyInt())).thenReturn(new Object());
        // Simulamos el guardado en BD
        when(ganadoRepository.save(any(Ganado.class))).thenReturn(ganadoGuardado);

        // 2. Ejecutar (Act)
        GanadoResponseDTO response = ganadoService.saveGanado(request);

        // 3. Verificar (Assert)
        assertNotNull(response);
        assertEquals(1, response.getId());
        assertEquals(request.getDiio(), response.getDiio());

        // Verificamos que los mocks fueron llamados exactamente 1 vez
        verify(ganadoRepository, times(1)).existsByDiio(request.getDiio());
        verify(propiedadClient, times(1)).obtenerPropiedadPorId(request.getPropiedadId());
        verify(ganadoRepository, times(1)).save(any(Ganado.class));
    }

    @Test
    @DisplayName("CP-02: Fallo por Validación de Negocio (DIIO duplicado)")
    void cp02_validacionDeNegocio_DiioDuplicado() {
        // 1. Preparar Datos de Entrada (Arrange)
        GanadoRequestDTO request = new GanadoRequestDTO();
        request.setDiio("DIIO-EXISTENTE");
        request.setPropiedadId(1);

        // Simulamos que el DIIO YA existe en la base de datos
        when(ganadoRepository.existsByDiio(request.getDiio())).thenReturn(true);

        // 2 & 3. Ejecutar y Verificar Excepción (Act & Assert)
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            ganadoService.saveGanado(request);
        });

        // Verificamos que el mensaje de error sea el correcto
        assertTrue(exception.getMessage().contains("ya está registrado"));

        // Verificamos que NUNCA se llamó a Feign ni se guardó en BD
        verify(propiedadClient, never()).obtenerPropiedadPorId(anyInt());
        verify(ganadoRepository, never()).save(any(Ganado.class));
    }
}