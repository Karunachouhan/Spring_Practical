package com.rays.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.rays.dao.UserDAO;
import com.rays.dto.UserDTO;

@Service
public class UserService {

	@Autowired
	private UserDAO userDao;

	@Transactional(propagation = Propagation.REQUIRED)
	public int add(UserDTO dto) {
		return userDao.add(dto);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void update(UserDTO dto) {
		userDao.update(dto);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void delete(int ID) {
		userDao.delete(ID);
	}

	@Transactional(readOnly = true) // by default false hota he
	public UserDTO findByPk(int id) {
		return userDao.findByPk(id);
	}

	@Transactional(readOnly = true)
	public UserDTO findByLogin(String login) {
		return userDao.findByLogin(login);
	}

	@Transactional(readOnly = true) 
	public List<UserDTO> search(UserDTO dto, int pageNo, int pageSize) {
		return userDao.search(dto, pageNo, pageSize);
	}
}
