package com.ps.atencionesveterinarias;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class AtencionesveterinariasApplication {

	public static void main(String[] args) {
		SpringApplication.run(AtencionesveterinariasApplication.class, args);
	}

}
