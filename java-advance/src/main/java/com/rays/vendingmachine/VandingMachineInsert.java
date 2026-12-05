package com.rays.vendingmachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class VandingMachineInsert {
	public static void main(String[] args) throws Exception {

		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			Statement stmt = conn.createStatement();

			int i = stmt.executeUpdate("insert into  vendingmachine values(1,'rtjnk','45 north',2,'5','on')");
			i = stmt.executeUpdate("insert into  vendingmachine values(2,'rmckr','cd mall',1,'6','off')");
			i = stmt.executeUpdate("insert into  vendingmachine values(3,'rnhfn','uniti mall',3,'7','off')");
			i = stmt.executeUpdate("insert into  vendingmachine values(4,'njnmk','tiger kindom',2,'3','on')");
			i = stmt.executeUpdate("insert into  vendingmachine values(5,'umikn','unkonwn',1,'4','off')");
			i = stmt.executeUpdate("insert into  vendingmachine values(6,'hjjjm','vijay nagar',1,'7','on')");
			i = stmt.executeUpdate("insert into  vendingmachine values(7,'huhju','subhash nagar',5,'0','off')");
			i = stmt.executeUpdate("insert into  vendingmachine values(8,'gynnj','sethi nagar',2,'2','on')");
			i = stmt.executeUpdate("insert into  vendingmachine values(9,'gyhij','shati gate',3,'1','off')");
			i = stmt.executeUpdate("insert into  vendingmachine values(10,'yuhjm','saket nagar',4,'9','on')");

			conn.commit();
		}

		catch (Exception e) {
			e.printStackTrace();
			conn.rollback();
		} finally {
			conn.close();
		}
	}
}