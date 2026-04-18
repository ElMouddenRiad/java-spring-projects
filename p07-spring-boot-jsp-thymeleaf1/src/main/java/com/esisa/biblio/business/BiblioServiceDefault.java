package com.esisa.biblio.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.esisa.biblio.dao.AuthorDao;
import com.esisa.biblio.models.Author;

@Service
public class BiblioServiceDefault implements BiblioService{
	@Autowired
	private AuthorDao authorDao;
	
	public BiblioServiceDefault() {
	}
	
	@Override
	public List<Author> getAllAuthors() {
		return authorDao.selectAll();
	}

}
