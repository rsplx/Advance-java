package com.rays.bundle;

import java.util.ResourceBundle;

public class TestResourceBundel {
	public static void main(String[] args) {
		 ResourceBundle rb = ResourceBundle.getBundle("com.rays.bundle.app");
		 
		 String driver = rb.getString("driver");
		 String url = rb.getString("url");
		 String user = rb.getString("username");
		 String password = rb.getString("password");
		 System.out.println(driver);
		 
			}

	}
