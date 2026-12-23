package com.rays.test;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

import com.rays.dao.UserDAO;
import com.rays.dto.UserDTO;
import com.rays.service.UserService;

@Component("testUser")
public class TestUserService {

	@Autowired
	private UserService userService;

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

		TestUserService test = context.getBean("testUser", TestUserService.class);

		// test.testAdd();
		// test.testUpdate();
		// test.testDelete();
		// test.testFindByPk();
		// test.testFindByLogin();
		// test.testAuthenticate();
		test.testSearch();

	}

	public void testAdd() {

		UserDTO dto = new UserDTO();
		dto.setId(2);
		dto.setFirstName("Khushi");
		dto.setLastName("Kumar");
		dto.setLogin("Khushi@gmail.com");
		dto.setPassword("pass123");
		userService.add(dto);

	}

	public void testUpdate() {

		UserDTO dto = new UserDTO();
		dto.setId(4);
		dto.setFirstName("Kamlesh");
		dto.setLastName("Kumar");
		dto.setLogin("kamlesh@gmail.com");
		dto.setPassword("pass123");
		userService.update(dto);

	}

	public void testDelete() {

		userService.delete(4);

	}

	public void testFindByPk() {
		UserDTO dto = userService.findByPk(1);
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
	}

	public void testFindByLogin() {
		UserDTO dto = userService.findByLogin("khushi@gmail.com");
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());

	}

	public void testAuthenticate() {
		UserDTO dto = userService.authenticate("khushi@gmail.com", "pass123");
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());

	}

	public void testSearch() {

		UserDTO dto = new UserDTO();

		List<UserDTO> list = userService.search(dto, 1, 5);

		System.out.println("Total Records: " + list.size());

		Iterator<UserDTO> it = list.iterator();

		while (it.hasNext()) {

			dto = it.next();

			System.out.println("ID: " + dto.getId());
			System.out.println("First Name: " + dto.getFirstName());
			System.out.println("Last Name: " + dto.getLastName());
			System.out.println("Login: " + dto.getLogin());
			System.out.println("Password: " + dto.getPassword());
		}
	}
}
