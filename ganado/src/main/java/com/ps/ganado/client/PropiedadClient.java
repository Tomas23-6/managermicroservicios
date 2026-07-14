package com.ps.ganado.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "propiedades")
public interface PropiedadClient {
    @GetMapping("/api/v1/propiedades/{id}")
    Object obtenerPropiedadPorId(@PathVariable("id") Integer id);
}
