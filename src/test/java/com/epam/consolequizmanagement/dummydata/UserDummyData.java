package com.epam.consolequizmanagement.dummydata;

import java.util.ArrayList;
import java.util.List;

import com.epam.quizapplication.model.User;

public class UserDummyData {
	private User user;
	private User admin;
	private User invalidUser,invalidAdmin;
	private List<User> userList = new ArrayList<>();
	public UserDummyData()
	{
		user= new User("sree","sreeDevi","user");
		admin=new User("admin","adminPassword","admin");
		invalidUser = new User("sree","sr","user");
		invalidAdmin = new User("shree","sree","admin");
		
		userList.add(user);
		userList.add(admin);
	}
	public List<User> getUserList() {
		return userList;
	}
	public void setUserList(List<User> userList) {
		this.userList = userList;
	}
	public User getInvalidUser() {
		return invalidUser;
	}
	public void setInvalidUser(User invalidUser) {
		this.invalidUser = invalidUser;
	}
	public User getInvalidAdmin() {
		return invalidAdmin;
	}
	public void setInvalidAdmin(User invalidAdmin) {
		this.invalidAdmin = invalidAdmin;
	}
	public User getUser() {
		return user;
	}
	
	public User getAdmin() {
		return admin;
	}
	

}
