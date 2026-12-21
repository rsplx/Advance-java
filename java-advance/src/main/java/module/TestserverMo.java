package module;

public class TestserverMo {
	public static void main(String[] args) throws Exception {
		
		server ser = new server();
		
		ser.setId(1);
		ser.setServerName("Server1");
		ser.setIpAddress("www.www.example.com");
		ser.setCpuUsage(75.5);
		ser.setMemoryUsage(60.2);
		ser.setServerStatus("Running");
		
		serverMo serMo = new serverMo();
		
		serMo.add(ser);
		
	}

}
