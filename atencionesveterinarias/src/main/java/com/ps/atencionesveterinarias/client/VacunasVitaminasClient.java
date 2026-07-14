package com.ps.atencionesveterinarias.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "vacunasvitaminas")
public interface VacunasVitaminasClient {
    @GetMapping("/api/v1/vacunasvitaminas/{id}")
    Object obtenerVacunaVitaminaPorId(@PathVariable("id") Integer id);
}
