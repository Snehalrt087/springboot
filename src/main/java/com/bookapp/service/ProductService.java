package com.bookapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookapp.Repo.ProductRepo;
import com.bookapp.model.Product;

@Service
public class ProductService {
	@Autowired
	private ProductRepo productRepo;
	
	public Product saveProduct(Product product) {
		return productRepo.save(product);
	}
	
	public List<Product> getAllProduct(){
		return productRepo.findAll();
	}
	
	public Product updateProduct(Product product) {
		return productRepo.save(product);
	}
	
	public void deleteById(Long id ) {
		productRepo.deleteById(id);
	}
}
