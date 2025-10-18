package com.codegnan.Productmanagement;



import java.util.List;

public class ProductApp {
	public static void main(String[] args) {
		ProductService service = new ProductServiceImpl();

		// Add Products
		service.addProduct(new Product(201, "Laptop", "Electronics", 75000,"online"));
		service.addProduct(new Product(202, "Chair", "Furniture", 2500,"cash"));
		service.addProduct(new Product(203, "Pen", "Stationery", 20,"online"));
		service.addProduct(new Product(204,"fridge","eletronics",20000,"payment cash"));
		// Get all
		System.out.println("ID\tName\tCategory\tPrice");
		System.out.println("------------------------------------------");
		List<Product> products = service.getAllProducts();
		for (Product p : products) {
			System.out.println(p);
		}

		// Get by ID
		try {
			Product p = service.getProductById(202);
			System.out.println("\nFound: " + p);
		} catch (ProductNotFoundException e) {
			System.out.println(e.getMessage());
		}

		// Update
		try {
			service.updateProduct(new Product(203, "Marker Pen", "Stationery", 35,"online"));
		} catch (ProductNotFoundException e) {
			System.out.println(e.getMessage());
		}

		// Delete
		try {
			service.deleteProduct(201);
		} catch (ProductNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}
}

