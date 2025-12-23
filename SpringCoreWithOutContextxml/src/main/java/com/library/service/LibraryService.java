package com.library.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.library.repository.BookRepository;

@Component
public class LibraryService {
	
	private int id;
	private String name;
	private BookRepository book;
	
	@Autowired
	public LibraryService(BookRepository book) {
		this.id=101;
		this.name="shah";
		this.book=book;
		
	}
	
	public void disp() {
		System.out.println("person id: "+id);
		System.out.println("person Name: "+name);
		System.out.println("Details: "+book.getDetails());
	}

}
