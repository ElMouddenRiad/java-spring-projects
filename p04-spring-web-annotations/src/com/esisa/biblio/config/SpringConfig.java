package com.esisa.biblio.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.esisa.biblio.models.Author;

@Configuration
@ComponentScan("com.esisa.biblio")
public class SpringConfig {
	public SpringConfig() {
		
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
