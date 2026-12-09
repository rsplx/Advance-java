package preaparestatement2;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Lost {
	public int add(bean1 ben) throws Exception {
		Connection conn = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("insert into lostandfound values(?, ?, ?, ?, ?, ?)");

			pstmt.setInt(1, ben.getId());
			pstmt.setString(2, ben.getItemName());
			pstmt.setString(3, ben.getItemColor());
			pstmt.setString(4, ben.getItemLocation());
			pstmt.setDate(5, new Date(ben.getLostDate().getTime()));
			pstmt.setString(6, ben.getContactNumber());

			int i = pstmt.executeUpdate();

			conn.commit();

			System.out.println("record inserted successfully row affected: " + i);

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return 0;

	}
}
