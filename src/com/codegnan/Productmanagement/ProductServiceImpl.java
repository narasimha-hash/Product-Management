package com.codegnan.Productmanagement;

import java.util.List;





public class ProductServiceImpl implements ProductService {
	final ProductDao dao = new ProductDaoImpl();

	@Override
	public void addProduct(Product product) {
		dao.saveProduct(product);
	}

	@Override
	public List<Product> getAllProducts() {
		return dao.getAllProducts();
	}

	@Override
	public Product getProductById(int id) throws ProductNotFoundException {
		return dao.getProductById(id);
	}

	@Override
	public void updateProduct(Product product) throws ProductNotFoundException {
		dao.updateProduct(product);
	}

	@Override
	public void deleteProduct(int id) throws ProductNotFoundException {
		dao.deleteProductById(id);
	}
}
