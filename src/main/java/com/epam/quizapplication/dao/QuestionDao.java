package com.epam.quizapplication.dao;

import java.util.List;

import org.springframework.stereotype.Component;

import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.utility.EntityClass;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
@Component
public class QuestionDao implements DBOperations<Question, Integer> {
	private EntityManagerFactory factory = EntityClass.getInstance();
	private EntityManager manager;

	public Question save(Question question) {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		manager.merge(question);
		manager.getTransaction().commit();
		manager.close();
		return question;

	}

	public List<Question> findAll() {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		List<Question> questions = manager.createQuery("select question from Question question", Question.class)
				.getResultList();
		manager.getTransaction().commit();
		manager.close();
		return questions;
	}

	public Question delete(Question question) {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		question = manager.find(Question.class, question.getId());
		manager.remove(question);
		manager.getTransaction().commit();
		manager.close();
		return question;
	}

	@Override
	public Question findById(Integer questionId) {
		manager = factory.createEntityManager();
		Question question = manager.find(Question.class, questionId);
		manager.close();
		return question;
	}

	@Override
	public Question deleteById(Integer questionId) {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		Question question = manager.find(Question.class, questionId);
		manager.remove(question);
		manager.getTransaction().commit();
		return question;
	}

	@Override
	public Question update(Question question, String newTopic) {
		question.setTopic(newTopic);
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		manager.merge(question);
		manager.getTransaction().commit();
		manager.close();
		return question;
	}

}
