package com.epam.consolequizmanagement.dao;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.BDDMockito.given;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.epam.consolequizmanagement.dummydata.UserDummyData;
import com.epam.quizapplication.dao.UserDao;
import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

@ExtendWith(value = MockitoExtension.class)
class UserDaoTest {
	@InjectMocks
	private  UserDao userDao;
	@Mock
	private  EntityManagerFactory factory;
	@Mock
	private  EntityTransaction entityTransaction;
	@Mock
	private  EntityManager entityManager;
	@Mock
	private TypedQuery<User> typedQuery;
	private User user;
	private User admin;
	private UserDummyData userDummy = new UserDummyData();

	@BeforeEach
	void setup() {
		given(factory.createEntityManager()).willReturn(entityManager);
		user = userDummy.getUser();
		admin = userDummy.getAdmin();
	}

	@Test
	void testSave() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		assertThat(userDao.save(user), is(user));
	}

	@Test
	void testFind() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		given(entityManager.find(User.class, user.getUserName())).willReturn(user);
		assertThat(userDao.findById(user.getUserName()), is(user));
		given(entityManager.createQuery("from User", User.class)).willReturn(typedQuery);
		assertNotNull(userDao.findAll());
	}

	@Test
	void testUpdate() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		assertThat(userDao.update(user, "Tony"), is(user));
	}

	@Test
	void testDelete() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		given(entityManager.find(User.class, user.getUserName())).willReturn(user);
		assertThat(userDao.delete(user), is(user));
		assertThat(userDao.deleteById(user.getUserName()), is(user));
	}

}
