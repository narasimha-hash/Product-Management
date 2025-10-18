package com.codegnan.Productmanagement;

import java.util.List;

public interface ProductDao {
	public void saveProduct(Product product);
	public Product getProductById(int id) throws ProductNotFoundException;
	List<Product> getAllProducts();
	public void updateProduct(Product product) throws ProductNotFoundException;
	public void deleteProductById(int id) throws ProductNotFoundException;	

}
