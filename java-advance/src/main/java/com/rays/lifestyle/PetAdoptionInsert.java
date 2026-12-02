package com.rays.lifestyle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class PetAdoptionInsert {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		Statement stmt = conn.createStatement();

		int i = stmt.executeUpdate("insert into pet values(1,'kalu','dog','male',2,'adopted')");
		int q = stmt.executeUpdate("insert into pet values(2,'fruti','cat','female',1,'adopted')");
		int t = stmt.executeUpdate("insert into pet values(3,'kharu','rabbit','male',3,'adopted')");
		int l = stmt.executeUpdate("insert into pet values(4,'tamu','parrot','female',2,'adopted')");
		int u = stmt.executeUpdate("insert into pet values(5,'crocu','hamster','male',1,'adopted')");
		int r = stmt.executeUpdate("insert into pet values(6,'machi','fish','female',1,'not adopted')");
		int o = stmt.executeUpdate("insert into pet values(7,'chotu','turtle','male',5,'not adopted')");
		int p = stmt.executeUpdate("insert into pet values(8,'pinku','guinea pig','female',2,'adopted')");
		int g = stmt.executeUpdate("insert into pet values(9,'chipku','lizard','male',3,'not adopted')");
		int h = stmt.executeUpdate("insert into pet values(10,'kobr','snake','female',4,'adopted')");

	}

}
