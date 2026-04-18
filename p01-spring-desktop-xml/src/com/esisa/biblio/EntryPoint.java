package com.esisa.biblio;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.esisa.biblio.business.BiblioService;
import com.esisa.biblio.dao.AuthorDao;
import com.esisa.biblio.models.Author;

public class EntryPoint {
	private ApplicationContext context;
	public EntryPoint() {
		loadContext();
		exp03();
	}
	
	void loadContext() {
		context = new ClassPathXmlApplicationContext("beans.xml");


	}
	
	void exp01() {
		Author a1 = context.getBean("a01", Author.class);
		System.out.println(a1);
		Author a2 = context.getBean("a01", Author.class);
		System.out.println(a2);
	}
	
	void exp02() {
		AuthorDao authorDao = context.getBean(AuthorDao.class);
		List<Author> authors = authorDao.select();
		for (Author author : authors) {
			System.out.println(" - " + author.getName());
		}
	}
	
	void exp03() {
		BiblioService service = context.getBean(BiblioService.class);
		List<Author> authors = service.authors();
		for (Author author : authors) {
			System.out.println(" - " + author.getName());
		}
	}
	
	public static void main(String[] args) {
		new EntryPoint();
	}
}
