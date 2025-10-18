package com.codegnan.Productmanagement;

import java.util.List;



public interface ProductService {
	
	void addProduct(Product product);
	List<Product> getAllProducts();
	Product getProductById(int id) throws ProductNotFoundException;
	void updateProduct(Product product) throws ProductNotFoundException;
	void deleteProduct(int id) throws ProductNotFoundException;

	}

