package com.rays.lifestyle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class PetAdoptionDelete {

	public static void main(String[] args) throws Exception {

		Connection conn = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			Statement stmt = conn.createStatement();

			int i = stmt.executeUpdate("delete from pet where id=10");

			conn.commit();

		} catch (SQLException e) {

			e.printStackTrace();
			conn.rollback();
			e.printStackTrace();
		} finally{
			conn.close();
		}

	}
}
