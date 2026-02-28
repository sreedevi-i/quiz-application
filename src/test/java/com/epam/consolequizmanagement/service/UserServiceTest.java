package com.epam.consolequizmanagement.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;

import java.sql.SQLIntegrityConstraintViolationException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.epam.consolequizmanagement.dummydata.UserDummyData;
import com.epam.quizapplication.dao.UserDao;
import com.epam.quizapplication.model.User;
import com.epam.quizapplication.service.UserService;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@TestMethodOrder(OrderAnnotation.class)
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

	private User user;
	private User admin;
	private User invalidUser;
	private UserDummyData userDummyData;
	@Mock
	private UserDao userDao;

	@InjectMocks
	private UserService userService;

	@BeforeEach
	void setup() {

		userDummyData = new UserDummyData();
		user = userDummyData.getUser();
		admin = userDummyData.getAdmin();
		invalidUser = userDummyData.getInvalidUser();

	}

	@Test
	void testRegister() throws SQLIntegrityConstraintViolationException {
		given(userDao.save(user)).willReturn(user);
		assertEquals("User Registered Successfully", userService.registerUser(user));

	}

	@Test
	@Order(2)
	void testCredentials() {
		given(userDao.findById(admin.getUserName())).willReturn(admin);
	//	given(userDao.findById(invalidUser.getUserName())).willReturn("notValid");
		assertThat(userService.checkCredentials(admin), is(true));
		//assertThat(userService.checkCredentials(invalidUser), is(false));
		assertThat(userService.checkAdmin(admin.getRole()), is(true));
		assertThat(userService.checkAdmin(user.getRole()), is(false));
	}

}
