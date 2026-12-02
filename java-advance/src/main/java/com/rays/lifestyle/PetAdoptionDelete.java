package com.rays.lifestyle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class PetAdoptionDelete {
	
	
	public static void
main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
		
		Statement stmt = conn.createStatement();
		
		int i = stmt.executeUpdate("delete from pet where id=10");
		
		
		
		
		
	}
}
