package com.example.gestion_citas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class GestionCitasApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionCitasApplication.class, args);
	}

}
