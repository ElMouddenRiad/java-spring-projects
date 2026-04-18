package com.esisa.biblio.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.esisa.biblio.models.Author;

@RestController
@RequestMapping("/api/authors")
public class AuthorRestController {
	@Autowired
	private List<Author> authors;
	
	public AuthorRestController() {
		
	}
	
	@GetMapping
	public List<Author> getAllAuthors() {
		return authors;
	}

}
