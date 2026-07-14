package com.ps.atencionesveterinarias;

import com.ps.atencionesveterinarias.model.AtencionVeterinaria;
import net.datafaker.Faker;
import org.assertj.core.api.Assert;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;

public class GestionAtencionVeterinarias {


    @Test
    void registrarAtencion(){
        Faker faker = new Faker();
        AtencionVeterinaria atencion = new AtencionVeterinaria();

        atencion.setFechaAplicacion(LocalDate.parse("2026-09-29"));
        atencion.setObservaciones(faker.lorem().sentence());
        atencion.setGanadoId(1);
        atencion.setVacunaVitaminaId(2);

        System.out.println(atencion);

        assertNotNull(atencion);
    }
}
