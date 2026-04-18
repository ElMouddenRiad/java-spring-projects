package com.esisa.biblio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ImportResource;

import com.esisa.biblio.models.Author;

@SpringBootApplication
@ImportResource("classpath:beans.xml")
public class P07SpringBootJspThymeleafApplication {

	public static void main(String[] args) {
		SpringApplication.run(P07SpringBootJspThymeleafApplication.class, args);
	}
	
	@Bean
	public Author a03() {
		return new Author(103, "Erich Gamma", 1961);
	}
	
	@Bean
	public String title() {
		return "Gestion des Bibliothèques";
	}

}
