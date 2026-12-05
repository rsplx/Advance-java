package com.rays.lostandfound;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class LostAndFoundInsert {
	public static void main(String[] args) throws Exception {

		Connection conn = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			Statement stmt = conn.createStatement();

			int i = stmt.executeUpdate("insert into lostandfound values(1, 'mobile', 'black','rajen nagar','2026-12-24','89806676')+(2, 'mobile', 'black','rajen nagar','2026-12-24','89806676')+(3, 'mobile', 'black','rajen nagar','2026-12-24','89806676')+(4, 'mobile', 'black','rajen nagar','2026-12-24','abrjdn')");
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
