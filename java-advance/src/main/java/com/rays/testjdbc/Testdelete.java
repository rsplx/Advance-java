package com.rays.testjdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Testdelete {

	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/rays", "root", "root");

		Statement stmt = conn.createStatement();

		int i = stmt.executeUpdate("delete from employee where id=1");

		System.out.println(" row(s) deleted :" + i);

	}

}
