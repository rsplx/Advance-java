package preaparestatement3;

import java.util.Iterator;
import java.util.List;

public class TestUserModel5 {

	public static void main(String[] args) throws Exception {

		testFindByPk();
		testFindByLogin();
		testSearch();

	}

	private static void testSearch() throws Exception {
		UserModel5 model = new UserModel5();
		UserBean5 bean = new UserBean5();

		bean.setFirstName("r");
		bean.setLastName("Sharma");
		
		List<UserBean5> list = model.search(bean, 1, 5);

		System.out.println("list size: " + list.size());

		Iterator<UserBean5> it = list.iterator();

		while (it.hasNext()) {
			bean = it.next();
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
			System.out.println("-------------");
		}
	}

	private static void testFindByPk() throws Exception {

		UserModel5 model = new UserModel5();
		UserBean5 bean = new UserBean5();

		bean = model.findByPk(3);

		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
		} else {
			System.out.println("user not found");
		}

	}

	private static void testFindByLogin() throws Exception {

		UserModel5 model = new UserModel5();
		UserBean5 bean = new UserBean5();

		bean = model.findByLogin("ram1234@gmail.com");

		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
		} else {
			System.out.println("user not found");
		}

	}

}