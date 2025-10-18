package com.codegnan.Productmanagement;

public class Product {
	private int id;
	private String pname;
	private String category;
	private double price;
	private String Mode;
	public Product(int id, String pname, String category, double price, String Mode) {
		super();
		this.id = id;
		this.pname = pname;
		this.category = category;
		this.price = price;
		this.Mode=Mode;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void setMode(String Mode) {
		this.Mode=Mode;
	}
	public String getMode() {
		return Mode;
	}
	@Override
	public String toString() {
		return "Product [id=" + id + ", pname=" + pname + ", category=" + category + ", price=" + price + ", Mode="
				+ Mode + "]";
	}
	
	
	

}
