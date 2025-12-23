package com.library.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.library.service.LibraryService;

public class MainApp {
	public static void main(String[] args) {
		
		ApplicationContext c=
				new AnnotationConfigApplicationContext(AooConfig.class);
	
	  LibraryService  ls= c.getBean(LibraryService.class);
	   ls.disp();
	}

}
