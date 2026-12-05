package com.rays.vendingmachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestUpdate {
	public static void main(String[] args) throws Exception {

		Connection conn = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			Statement stmt = conn.createStatement();

			int i = stmt.executeUpdate("UPDATE vendingmachine SET availableproducts = 56 WHERE id = 6;");

			conn.commit();

		} catch (SQLException e) {

			e.printStackTrace();
			conn.rollback();
		}

		finally {
			conn.close();
		}
	}
}
