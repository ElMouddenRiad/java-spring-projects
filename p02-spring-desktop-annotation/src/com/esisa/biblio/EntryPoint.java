package com.esisa.biblio;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.esisa.biblio.business.BiblioService;
import com.esisa.biblio.config.SpringConfig;
import com.esisa.biblio.dao.AuthorDao;
import com.esisa.biblio.models.Author;

public class EntryPoint {
	private ApplicationContext context;
	public EntryPoint() {
		loadContext();
		exp03();
	}
	
	void loadContext() {
		context = new AnnotationConfigApplicationContext(SpringConfig.class);


	}
	
	void exp00() {
		Author a = context.getBean(Author.class);
		System.out.println(a);
	}
	
	void exp01() {
		Author a1 = context.getBean("a1", Author.class);
		System.out.println(a1);
		Author a2 = context.getBean("a2", Author.class);
		System.out.println(a2);
	}
	
	void exp02() {
		AuthorDao authorDao = context.getBean(AuthorDao.class);
		List<Author> authors = authorDao.select();
		if (authors != null) {
			for (Author author : authors) {
				System.out.println(" - " + author.getName());
			}
		}
		else {
			System.out.println("Pas d'auteurs trouvés");
		}
	}
	
	void exp03() {
		BiblioService service = context.getBean(BiblioService.class);
		List<Author> authors = service.authors();
		if (authors != null) {
			for (Author author : authors) {
				System.out.println(" - " + author.getName());
			}
		}
		else {
			System.out.println("Pas d'auteurs trouvés");
		}
	}
	
	public static void main(String[] args) {
		new EntryPoint();
	}
}
