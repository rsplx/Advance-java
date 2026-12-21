package module;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class serverMo {

	public int add(server ser) throws Exception {

		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			conn.setAutoCommit(false);

			PreparedStatement pst = conn.prepareStatement("insert into server values(?,?,?,?,?,?");

			pst.setInt(1, ser.getId());
			pst.setString(2, ser.getServerName());
			pst.setString(3, ser.getIpAddress());
			pst.setDouble(4, ser.getCpuUsage());
			pst.setDouble(5, ser.getMemoryUsage());
			pst.setString(6, ser.getServerStatus());

			int i = pst.executeUpdate();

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
