import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class testupdate {
	
	public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/rays", "root", "root");

		Statement stmt = conn.createStatement();
		
		int i = stmt.executeUpdate("update employee set name='sai' where id=1");
		
		

		System.out.println(" row(s) updated :"+ i);
		
		

		
		
		
		
		
		
		
	}

}
