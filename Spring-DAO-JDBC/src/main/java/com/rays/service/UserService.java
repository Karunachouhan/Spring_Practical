package com.rays.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rays.dao.UserDAO;
import com.rays.dto.UserDTO;

@Service
public class UserService {

	@Autowired
	private UserDAO userdao;

	@Transactional
	public int add(UserDTO dto) {
		return userdao.add(dto);
	}

	@Transactional
	public void update(UserDTO dto) {
		userdao.update(dto);
	}

	@Transactional
	public void delete(int id) {
		userdao.delete(id);
	}

	public UserDTO findByPk(int id) {
		return userdao.findByPk(id);
	}

	public UserDTO findByLogin(String login) {
		return userdao.findByLogin(login);
	}

	public UserDTO authenticate(String login, String password) {
		return userdao.authenticate(login, password);

	}

	public List<UserDTO> search(UserDTO dto, int pageNo, int pageSize) {
		return userdao.search(dto, pageNo, pageSize);

	}

}
