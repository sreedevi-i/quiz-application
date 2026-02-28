package com.epam.quizapplication.dao;

import java.util.List;

import org.springframework.stereotype.Component;

import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.model.Quiz;
import com.epam.quizapplication.utility.EntityClass;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
@Component
public class QuizDao implements DBOperations<Quiz, Integer> {
	private EntityManagerFactory factory = EntityClass.getInstance();

	private EntityManager manager;

	@Override
	public Quiz save(Quiz quiz) {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		manager.merge(quiz);
		manager.getTransaction().commit();
		manager.close();

		return quiz;
	}

	@Override
	public List<Quiz> findAll() {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		List<Quiz> quizList = manager.createQuery("select quiz from Quiz quiz", Quiz.class).getResultList();
		manager.getTransaction().commit();
		manager.close();
		return quizList;
	}

	@Override
	public Quiz delete(Quiz quiz) {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		quiz = manager.find(Quiz.class, quiz.getId());
		List<Question> questions = quiz.getQuestions();
		questions.forEach(question -> question.setQuiz(null));
		manager.remove(quiz);
		manager.getTransaction().commit();
		manager.close();
		return quiz;
	}

	@Override
	public Quiz findById(Integer quizId) {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		Quiz quiz = manager.find(Quiz.class, quizId);
		manager.getTransaction().commit();
		manager.close();
		return quiz;
	}

	@Override
	public Quiz deleteById(Integer quizId) {
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		Quiz quiz = manager.find(Quiz.class, quizId);
		List<Question> questions = quiz.getQuestions();
		questions.forEach(question -> question.setQuiz(null));
	//	quiz = manager.merge(quiz);
		manager.remove(quiz);
		manager.getTransaction().commit();
		manager.close();
		return quiz;
	}

	@Override
	public Quiz update(Quiz quiz, String newTopic) {
		quiz.setTopic(newTopic);
		manager = factory.createEntityManager();
		manager.getTransaction().begin();
		manager.merge(quiz);
		manager.getTransaction().commit();
		manager.close();
		return quiz;
	}

}
