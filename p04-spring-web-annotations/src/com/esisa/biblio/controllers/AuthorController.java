package com.esisa.biblio.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.esisa.biblio.business.BiblioService;
import com.esisa.biblio.models.Author;
@Controller
public class AuthorController {
	private BiblioService service;
	
	public AuthorController(BiblioService service) {
		super();
		this.service = service;
	}
	
	
	@GetMapping("authors-list")
	public String getAllAuthors(Model model) {
		List<Author> authors = service.authors();
		model.addAttribute("authors", authors);
		return "/views/authors-list.jsp";
	}
}

