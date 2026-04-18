package com.esisa.biblio.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.esisa.biblio.models.Author;

@Controller
public class AuthorController {
	@Autowired
	private List<Author> authors;
	
	@GetMapping("/api/authors")
	@ResponseBody
	public List<Author> getAllAuthors() {
		return authors;
	}

	@GetMapping("authors-list")
	public String authorsList(Model model) {
		model.addAttribute("authors",authors);
		return "authors-list";
	}
}
