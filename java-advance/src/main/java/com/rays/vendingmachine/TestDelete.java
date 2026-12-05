package com.rays.vendingmachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDelete {

	public static void main(String[] args) throws Exception {

		Connection conn = null;
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");

		conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		conn.setAutoCommit(false);
		
		
		Statement stmt = conn.createStatement();

		int i = stmt.executeUpdate("delete from vendingmachine where id=10");


		} catch (SQLException e) {

			e.printStackTrace();
			conn.rollback();
		}

		finally {
			conn.close();
		}
	}
	}
