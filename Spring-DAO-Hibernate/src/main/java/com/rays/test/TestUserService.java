package com.rays.test;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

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
		test.testSearch();

	}

	private void testAdd() {
		UserDTO dto = new UserDTO();

		// dto.setId(1);
		dto.setFirstName("Karuna");
		dto.setLastName("Chouhan");
		dto.setLogin("kannu@gmail.com");
		dto.setPassword("k123");

		userService.add(dto);
	}

	public void testUpdate() {
		UserDTO dto = new UserDTO();

		dto.setFirstName("Chinmay");
		dto.setLastName("Khede");
		dto.setLogin("chinmay@gmail.com");
		dto.setPassword("c123");
		dto.setId(1);

		userService.update(dto);
	}

	public void testDelete() {
		userService.delete(1);
	}

	public void testFindByPk() {
		UserDTO dto = userService.findByPk(2);

		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
	}

	public void testFindByLogin() {
		UserDTO dto = userService.findByLogin("kannu@gmail.com");

		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
	}

	public void testSearch() {
		UserDTO dto = new UserDTO();
		List<UserDTO> list = userService.search(dto, 0, 5);

		Iterator<UserDTO> it = list.iterator();
		while (it.hasNext()) {
			dto = it.next();
			System.out.println(dto.getId());
			System.out.println(dto.getFirstName());
			System.out.println(dto.getLastName());
			System.out.println(dto.getLogin());
			System.out.println(dto.getPassword());
			System.out.println("-----------------------------------------");

		}
	}
}
