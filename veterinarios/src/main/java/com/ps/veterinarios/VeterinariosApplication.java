package com.ps.veterinarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class VeterinariosApplication {

	public static void main(String[] args) {
		SpringApplication.run(VeterinariosApplication.class, args);
	}

}
