package com.ps.atencionesveterinarias.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ganado")
public interface GanadoClient {
    @GetMapping("/api/v1/ganado/{id}")
    Object obtenerGanadoPorId(@PathVariable("id") Integer id);
}
