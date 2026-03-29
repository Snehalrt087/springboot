package com.bookapp.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookapp.model.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {

}
