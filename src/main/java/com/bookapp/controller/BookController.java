package com.bookapp.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookapp.model.Book;
import com.bookapp.service.BookService;

@RestController
@RequestMapping("/Book")
public class BookController {
	@Autowired
	private BookService service;
	
	@PostMapping
	public Book addBook(@RequestBody Book book) {
		return service.saveBook(book);
	}
	
	@GetMapping
	public List<Book> getAllBooks(){
		return service.getAllBooks();
	}
	
	@PostMapping
	public Book updateBook(@RequestBody Book book) {
		return service.saveBook(book);
	}
	
	@DeleteMapping("/{id}")
	public String deleteBook(@PathVariable Long id) {
		service.deleteById(id);
		return "Delete book";
		
	}
	

}
