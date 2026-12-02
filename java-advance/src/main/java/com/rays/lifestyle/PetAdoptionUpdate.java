package com.rays.lifestyle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class PetAdoptionUpdate {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		Statement stmt = conn.createStatement();

		int i = stmt.executeUpdate("UPDATE pet SET adoptionstatus = 'adopted' WHERE id = 6;");

	}
}
