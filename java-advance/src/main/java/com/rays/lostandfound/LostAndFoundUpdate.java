package com.rays.lostandfound;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class LostAndFoundUpdate {
	public static void main(String[] args) throws Exception {

		Connection conn = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			Statement stmt = conn.createStatement();

			int i = stmt.executeUpdate("UPDATE lostandfound SET itemname = 'calculator', itemcolour = 'white', lostlocation = 'sethi nagar', itemdate = '2026-12-25', itemcontact = '89806676' WHERE id = 1;");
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


