package com.esisa.biblio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.esisa.biblio.models.Author;

@SpringBootApplication
public class P05SpringBootJspApplication {

	public static void main(String[] args) {
		SpringApplication.run(P05SpringBootJspApplication.class, args);
	}

	@Bean
	public Author a1() {
		return new Author(101, "Rod Johnson", 1970);
	}
	
	@Bean
	public Author a2() {
		return new Author(102, "Tim Berners-Lee", 1955);
	}
}
