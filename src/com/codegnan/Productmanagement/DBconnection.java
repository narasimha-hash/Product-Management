package com.codegnan.Productmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
	private static final String jdbc_URL="jdbc:mysql://localhost:3306/project";
	private static final String userName="root";
	private static final String password="Nara@1234";
	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(jdbc_URL, userName,password);
	}

}