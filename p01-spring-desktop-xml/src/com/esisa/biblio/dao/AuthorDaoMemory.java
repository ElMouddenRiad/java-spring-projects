package com.esisa.biblio.dao;

import java.util.List;
import java.util.Vector;

import com.esisa.biblio.models.Author;

public class AuthorDaoMemory implements AuthorDao{
	private List<Author> authors;

	public AuthorDaoMemory() {
		authors = new Vector<Author>();
		authors.add(new Author(101, "Tim Berners-Lee", 1955));
		authors.add(new Author(102, "Rod Johnson", 1970));
		authors.add(new Author(103, "James Gosling", 1955));
	}
	
	public void setAuthors(List<Author> authors) {
		this.authors = authors;
	}

	@Override
	public List<Author> select() {
		return authors;
	}
	
}
