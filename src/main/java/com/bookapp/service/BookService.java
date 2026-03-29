package com.bookapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookapp.Repo.BookRepository;
import com.bookapp.model.Book;

@Service
public class BookService {

	
	@Autowired
	private BookRepository bookRepository;
	
	public Book  saveBook(Book book) {
		return bookRepository.save(book);
				
	}
	public List<Book> getAllBooks(){
		return bookRepository.findAll();
	}
	
	public Book updateBook(Book book) {
		return bookRepository.save(book);
		
	}
	
	public void deleteById(Long id) {
		bookRepository.deleteById(id);
	}
}
