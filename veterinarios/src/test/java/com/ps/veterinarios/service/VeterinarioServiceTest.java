package com.ps.veterinarios.service;

import com.ps.veterinarios.dto.VeterinarioRequestDTO;
import com.ps.veterinarios.dto.VeterinarioResponseDTO;
import com.ps.veterinarios.model.Veterinario;
import com.ps.veterinarios.repository.VeterinarioRepository;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class VeterinarioServiceTest {

    @Mock
    private VeterinarioRepository veterinarioRepository;

    @InjectMocks
    private VeterinarioService veterinarioService;

    private Faker faker;

    @BeforeEach
    void setUp() {
        this.faker = new Faker();
    }

    @Test
    @DisplayName("Debe registrar un veterinario exitosamente usando DataFaker")
    void registroExitosoVeterinario() {

        String licenciaAleatoria = "LIC-" + faker.number().digits(5);

        VeterinarioRequestDTO requestDTO = new VeterinarioRequestDTO();
        requestDTO.setNombre(faker.name().fullName());
        requestDTO.setLicenciaProfesional(licenciaAleatoria);
        requestDTO.setEspecialidad("Cirugía Mayor");
        requestDTO.setTelefono(faker.phoneNumber().cellPhone());

        Veterinario veterinarioGuardado = new Veterinario();
        veterinarioGuardado.setId(1);
        veterinarioGuardado.setNombre(requestDTO.getNombre());
        veterinarioGuardado.setLicenciaProfesional(requestDTO.getLicenciaProfesional());
        veterinarioGuardado.setEspecialidad(requestDTO.getEspecialidad());
        veterinarioGuardado.setTelefono(requestDTO.getTelefono());

        when(veterinarioRepository.existsByLicenciaProfesional(licenciaAleatoria)).thenReturn(false);
        when(veterinarioRepository.save(any(Veterinario.class))).thenReturn(veterinarioGuardado);

        VeterinarioResponseDTO resultado = veterinarioService.saveVeterinario(requestDTO);

        assertNotNull(resultado);
        assertEquals(1, resultado.getId());
        assertEquals(licenciaAleatoria, resultado.getLicenciaProfesional());
        verify(veterinarioRepository, times(1)).save(any(Veterinario.class));
    }

    @Test
    @DisplayName("Debe lanzar excepción si la licencia profesional ya existe")
    void registroFallaLicenciaDuplicada() {

        String licenciaExistente = "LIC-55555";
        VeterinarioRequestDTO requestDTO = new VeterinarioRequestDTO();
        requestDTO.setLicenciaProfesional(licenciaExistente);

        when(veterinarioRepository.existsByLicenciaProfesional(licenciaExistente)).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> {
            veterinarioService.saveVeterinario(requestDTO);
        });

        verify(veterinarioRepository, never()).save(any(Veterinario.class));
    }
}