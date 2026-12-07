package com.rays.preparestatement;

import java.util.Date;

public class TestUserModel {

	public static void main(String[] args) throws Exception {

		UserBean bean = new UserBean();

		bean.setId(16);
		bean.setFirstName("Neel");
		bean.setLastName("Rawal");
		bean.setLogin("nell@gmail.com");
		bean.setPassword("pass123");
		bean.setDob(new Date());

		UserModel model = new UserModel();
		model.add(bean);

		model.delete(13);
		
		
	}

}