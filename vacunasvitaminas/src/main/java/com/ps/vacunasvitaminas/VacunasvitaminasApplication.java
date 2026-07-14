package com.ps.vacunasvitaminas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class VacunasvitaminasApplication {

	public static void main(String[] args) {
		SpringApplication.run(VacunasvitaminasApplication.class, args);
	}

}
