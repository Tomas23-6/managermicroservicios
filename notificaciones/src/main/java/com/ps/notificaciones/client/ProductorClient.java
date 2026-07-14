package com.ps.notificaciones.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "productores")
public interface ProductorClient {
    @GetMapping("/api/v1/productores/{id}")
    Object obtenerProductorPorId(@PathVariable("id") Integer id);
}
