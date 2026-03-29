package com.bookapp.Repo;


import com.bookapp.model.Book;

import org.springframework.data.jpa.repository.JpaRepository;



public interface BookRepository extends JpaRepository<Book,Long> {

}
