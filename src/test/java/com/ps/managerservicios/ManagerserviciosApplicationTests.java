package com.ps.managerservicios;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ManagerserviciosApplicationTests {

	@Autowired
	private WebTestClient webClient;

	@Test
	@DisplayName("CP-05: El Gateway debe interceptar y enrutar las peticiones de Ganado")
	void enrutarPeticionAGanado() {
		webClient.get()
				.uri("/api/v1/ganado")
				.exchange()

				.expectStatus().value(status -> {
					org.junit.jupiter.api.Assertions.assertTrue(
							status >= 500 && status < 600,
							"Se esperaba un error de enrutamiento 5xx (ej: 503 Service Unavailable), pero se obtuvo: " + status
					);
				});
	}

	@Test
	@DisplayName("CP-05: El Gateway debe interceptar y enrutar las peticiones de Veterinarios")
	void enrutarPeticionAVeterinarios() {
		webClient.get()
				.uri("/api/v1/veterinarios")
				.exchange()
				.expectStatus().value(status -> {
					org.junit.jupiter.api.Assertions.assertTrue(
							status >= 500 && status < 600,
							"Se esperaba un error de enrutamiento 5xx para veterinarios, pero se obtuvo: " + status
					);
				});
	}

	@Test
	@DisplayName("El Gateway debe rechazar inmediatamente rutas que no estén configuradas")
	void enrutarPeticionInvalida() {
		webClient.get()
				.uri("/api/v1/ruta-falsa-inexistente")
				.exchange()
				.expectStatus().isNotFound(); }
}