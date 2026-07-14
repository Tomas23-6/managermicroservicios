package com.ps.ganado;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class GanadoApplication {

	public static void main(String[] args) {
		SpringApplication.run(GanadoApplication.class, args);
	}

}
