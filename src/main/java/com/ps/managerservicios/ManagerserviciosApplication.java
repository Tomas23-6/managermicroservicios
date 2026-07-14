package com.ps.managerservicios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ManagerserviciosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ManagerserviciosApplication.class, args);
	}
}