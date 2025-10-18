package com.codegnan.Productmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;



public class ProductDaoImpl implements ProductDao {

	@Override
	public void saveProduct(Product product) {
		String sql = "INSERT INTO Product (id, pname, category, price, mode) VALUES (?, ?, ?, ?, ?)";
		try (Connection con = DBconnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, product.getId());
			ps.setString(2, product.getPname());
			ps.setString(3, product.getCategory());
			ps.setDouble(4, product.getPrice());
			ps.setString(5, product.getMode());  // added mode
			ps.executeUpdate();
			System.out.println("Product saved: " + product);
		} catch (SQLException e) {
			System.out.println("Save failed: " + e.getMessage());
		}
	}

	@Override
	public List<Product> getAllProducts() {
		List<Product> list = new ArrayList<>();
		String sql = "SELECT * FROM product";
		try (Connection con = DBconnection.getConnection();
			 Statement st = con.createStatement();
			 ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				list.add(new Product(
					rs.getInt("id"),
					rs.getString("pname"),
					rs.getString("category"),
					rs.getDouble("price"),
					rs.getString("mode") // added mode
				));
			}
		} catch (SQLException e) {
			System.out.println("Fetch failed: " + e.getMessage());
		}
		return list;
	}

	@Override
	public Product getProductById(int id) throws ProductNotFoundException {
		String sql = "SELECT * FROM Product WHERE id = ?";
		try (Connection con = DBconnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new Product(
					rs.getInt("id"),
					rs.getString("pname"),
					rs.getString("category"),
					rs.getDouble("price"),
					rs.getString("mode") // added mode
				);
			} else {
				throw new ProductNotFoundException("Product ID not found: " + id);
			}
		} catch (SQLException e) {
			throw new ProductNotFoundException("Database error: " + e.getMessage());
		}
	}

	@Override
	public void updateProduct(Product product) throws ProductNotFoundException {
		String sql = "UPDATE Product SET pname=?, category=?, price=?, mode=? WHERE id=?";
		try (Connection con = DBconnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, product.getPname());
			ps.setString(2, product.getCategory());
			ps.setDouble(3, product.getPrice());
			ps.setString(4, product.getMode()); // added mode
			ps.setInt(5, product.getId());
			int rows = ps.executeUpdate();
			if (rows == 0)
				throw new ProductNotFoundException("Update failed. ID not found: " + product.getId());
			System.out.println("Product updated: " + product);
		} catch (SQLException e) {
			System.out.println("Update failed: " + e.getMessage());
		}
	}

	@Override
	public void deleteProductById(int id) throws ProductNotFoundException {
		String sql = "DELETE FROM product WHERE id=?";
		try (Connection con = DBconnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			if (rows == 0)
				throw new ProductNotFoundException("Delete failed. ID not found: " + id);
			System.out.println("Deleted product ID: " + id);
		} catch (SQLException e) {
			System.out.println("Delete failed: " + e.getMessage());
		}
	}
}

