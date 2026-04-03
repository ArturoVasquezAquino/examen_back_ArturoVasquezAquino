package com.example.examen_back_ArturoVasquezAquino;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
public class ExamenBackArturoVasquezAquinoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExamenBackArturoVasquezAquinoApplication.class, args);
	}

}
