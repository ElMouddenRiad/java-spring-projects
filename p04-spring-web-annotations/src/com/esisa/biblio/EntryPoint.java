package com.esisa.biblio;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration.Dynamic;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import com.esisa.biblio.config.SpringConfig;

public class EntryPoint implements WebApplicationInitializer {

	public EntryPoint() {
		System.out.println("### new EntryPoint()");
	}
	
	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {
		System.out.println("### on startup");
		
			AnnotationConfigWebApplicationContext context = 
					new AnnotationConfigWebApplicationContext();
		context.register(SpringConfig.class);
		
		new DispatcherServlet(context);
		Dynamic controller = servletContext.addServlet("controller", new DispatcherServlet(context));
		controller.addMapping("/biblio/*");
		controller.setLoadOnStartup(1);
	}

}
