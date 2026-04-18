package com.esisa.biblio.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.esisa.biblio.models.Author;

@Controller
public class AuthorController {
	@Autowired
	private List<Author> authors;
	
	public AuthorController() {
		
	}
	
	@GetMapping("authors-list")
	public String getAllAuthors(Model model) {
		model.addAttribute("authors", authors);
		return "authors-list";
	}

}
