package com.epam.quizapplication.utility;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityClass {
	private static EntityManagerFactory factory;

	private EntityClass() {

	}

	public static EntityManagerFactory getInstance() {

		if (factory == null) {
			factory = Persistence.createEntityManagerFactory("my-local-sql");
		}
		return factory;
	}

}
