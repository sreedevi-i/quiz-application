package com.epam.quizapplication.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.epam.quizapplication.exception.UserDoesNotExistException;
import com.epam.quizapplication.model.User;
import com.epam.quizapplication.utility.EntityClass;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
@Component
public class UserDao implements DBOperations<User, String> {
	private EntityManagerFactory factory = EntityClass.getInstance();

	private EntityManager manager;

	public UserDao() {
		super();
	}

	@Override
	public User save(User user) {
			manager = factory.createEntityManager();
			manager.getTransaction().begin();
			manager.persist(user);
			manager.getTransaction().commit();
			manager.close();
		

		return user;
	}

	@Override
	public User findById(String userName) {
		manager = factory.createEntityManager();
		User user = manager.find(User.class, userName);
		manager.close();
		return Optional.ofNullable(user).orElseThrow(UserDoesNotExistException::new);
	}

	@Override
	public List<User> findAll() {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		List<User> users = manager.createQuery("from User",User.class).getResultList();
		manager.getTransaction().commit();
		manager.close();
		return users;
	}

	@Override
	public User delete(User user) {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		manager.remove(user);
		manager.getTransaction().commit();
		manager.close();
		return user;
	}

	@Override
	public User deleteById(String id) {
		manager = factory.createEntityManager();
		User user = findById(id);
		manager.getTransaction().begin();
		manager.remove(user);
		manager.getTransaction().commit();
		manager.close();
		return user;

	}

	@Override
	public User update(User user, String name) {
		user.setName(name);
		manager = factory.createEntityManager();
		manager.getTransaction().begin();

		manager.merge(user);
		manager.getTransaction().commit();
		manager.close();
		return user;
	}

}
