package com.epam.quizapplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.epam.quizapplication.dao.DBOperations;
import com.epam.quizapplication.model.User;
@Component
public class UserService {
	@Autowired
	private DBOperations<User, String> userDao;

	public String registerUser(User user) {
		userDao.save(user);
		return "User Registered Successfully";
	}

	public boolean checkCredentials(User user) {
		return userDao.findById(user.getUserName()).getPassword().equals(user.getPassword());

	}

	public boolean checkAdmin(String role) {
		return role.equals("admin");
	}

}
