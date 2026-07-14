package com.ps.citasveterinarias.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient (name = "veterinarios")
public interface VeterinarioClient {
    @GetMapping("/api/v1/veterinarios/{id}")
    Object obtenerVeterinarioPorId(@PathVariable("id") Integer id);
}
