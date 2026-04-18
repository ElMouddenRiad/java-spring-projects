package com.esisa.biblio.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.esisa.biblio.business.BiblioService;
import com.esisa.biblio.models.ApplicationProperties;

@Controller
public class BiblioController {
	private BiblioService service;
	@Autowired
	private String title;
	@Autowired
	private ApplicationProperties properties;

	public BiblioController(BiblioService service) {
		super();
		this.service = service;
	}
	
	@GetMapping("authors-list")
	public String authorsList(Model model) {
		model.addAttribute("authors", service.getAllAuthors());
		model.addAttribute("title", title);
		return "authors-list";
	}
	
	@GetMapping("application-properties")
	public String applicationProperties(Model model) {
		model.addAttribute("properties", properties);
		model.addAttribute("title", title);
		return "application-properties";
	}
	

}
