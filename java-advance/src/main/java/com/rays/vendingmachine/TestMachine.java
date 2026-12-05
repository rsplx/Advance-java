package com.rays.vendingmachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestMachine {

	public static void main(String[] args) throws Exception {
  
			Connection conn = null;
			
			  
			
			try { 
			Class.forName("com.mysql.cj.jdbc.Driver");

		    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		    conn.setAutoCommit(false);
		    Statement stmt = conn.createStatement();

			ResultSet rs = stmt.executeQuery("select * from vendingmachine");

			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getInt(4) + " "
						+ rs.getInt(5) + " " + rs.getString(6));
			}


			} catch (SQLException e) {

				e.printStackTrace();
				conn.rollback();
			}

			finally {
				conn.close();

		}
	
		}
}
