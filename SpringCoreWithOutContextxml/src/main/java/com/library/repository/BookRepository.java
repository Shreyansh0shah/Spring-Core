package com.library.repository;

import org.springframework.stereotype.Component;

@Component
public class BookRepository {
	
	private String title="java";
	private String author="Gosling";
	private int pages=500;
	
	public String getDetails() {
		return title+ ", "+author+" - "+pages;
	}
			

}
