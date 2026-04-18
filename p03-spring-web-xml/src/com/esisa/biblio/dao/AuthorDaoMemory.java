package com.esisa.biblio.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.esisa.biblio.models.Author;

@Repository
public class AuthorDaoMemory implements AuthorDao{
	@Autowired
	private List<Author> authors;

	public AuthorDaoMemory() {

	}
	
	public void setAuthors(List<Author> authors) {
		this.authors = authors;
	}

	@Override
	public List<Author> select() {
		return authors;
	}
	
}
