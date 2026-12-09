package preaparestatement2;



import java.sql.Date;

import com.rays.preparestatement.UserModel;

public class TestLost {
	public static void main(String[] args) throws Exception {
		
		bean1 ben = new bean1();
		ben.setId(5);
		ben.setItemName("Wallet");
		ben.setItemColor("Black");
		ben.setItemLocation("Park");
		ben.setLostDate(new Date(0));
		ben.setContactNumber("1234567890");
		
		Lost lost = new Lost();
		
	
		lost.add(ben);

	
		
		
		
		
		
		
		
		
		
	}

}
