package com.esisa.biblio.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.esisa.biblio.models.Author;

@Repository
public class AuthorDaoBeans implements AuthorDao{
	private List<Author> authors;

	public AuthorDaoBeans() {
	}
	
	@Override
	public List<Author> selectAll() {
		return authors;
	}

}
