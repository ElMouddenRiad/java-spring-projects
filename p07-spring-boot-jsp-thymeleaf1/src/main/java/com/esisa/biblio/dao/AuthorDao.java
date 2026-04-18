package com.esisa.biblio.dao;

import java.util.List;

import com.esisa.biblio.models.Author;

public interface AuthorDao {
	public List<Author> selectAll();
}
