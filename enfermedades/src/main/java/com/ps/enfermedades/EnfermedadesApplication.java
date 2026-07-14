package com.ps.enfermedades;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class EnfermedadesApplication {

	public static void main(String[] args) {
		SpringApplication.run(EnfermedadesApplication.class, args);
	}

}
