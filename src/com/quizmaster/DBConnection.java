package com.quizmaster;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
	public static Connection getConnection() throws SQLException {
	Connection con = null;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/javabackend", "root", "root");

	} catch (ClassNotFoundException e) {
		e.printStackTrace();
	}
	return con;
}
}

