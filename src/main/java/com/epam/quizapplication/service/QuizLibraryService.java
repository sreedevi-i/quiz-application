package com.epam.quizapplication.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.epam.quizapplication.dao.DBOperations;
import com.epam.quizapplication.dao.QuestionDao;
import com.epam.quizapplication.dao.QuizDao;
import com.epam.quizapplication.exception.QuizNotFoundException;
import com.epam.quizapplication.model.Options;
import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.model.Quiz;
@Component
public class QuizLibraryService {

	@Autowired
	private DBOperations<Quiz, Integer> quizDao ;
	
	@Autowired
	private DBOperations<Question,Integer> questionDao;

	public Quiz add(Quiz quiz) {
		return Optional.ofNullable(quizDao.save(quiz)).orElseThrow(QuizNotFoundException::new);
	}

	public Quiz findById(Integer quizId) {
		return Optional.ofNullable(quizDao.findById(quizId)).orElseThrow(QuizNotFoundException::new);
	}

	public List<Quiz> findAll() {
		return Optional.ofNullable(quizDao.findAll()).orElseThrow(QuizNotFoundException::new);
	}

	public Quiz deleteById(Integer quizId) {
		Quiz quiz = findById(quizId);
		return Optional.ofNullable(quizDao.delete(quiz)).orElseThrow(QuizNotFoundException::new);
	}

	public Quiz updateTopic(Integer quizId, String newTopic) {
		Quiz quiz = findById(quizId);
		return Optional.ofNullable(quizDao.update(quiz, newTopic)).orElseThrow(QuizNotFoundException::new);
	}

	public boolean checkQuizAvailability() {
		return !quizDao.findAll().isEmpty();
	}

	public List<Quiz> getQuizWhenQuizListIsEmpty() {
		List<Options> options1 = new ArrayList<>();
		options1.add(new Options("Java is a software"));
		options1.add(new Options("Java is a hardware"));
		options1.add(new Options("Java is object oriented programming language"));
		options1.add(new Options("Java is a procedural programming language"));
		Question question1 = new Question("What is java", options1, "C", "easy", "java");
		List<Options> options2 = new ArrayList<>();
		options2.add(new Options("Java is a advanced programming language"));
		options2.add(new Options("It uses bytecode for execution"));
		options2.add(new Options("Class Compilation"));
		options2.add(new Options("All of the above"));
		question1.setOptions(options1);

		questionDao.save(question1);

		Question question2 = new Question("Why is java platform independent", options2, "B", "easy", "java");
		question2.setOptions(options2);
		questionDao.save(question2);
		Quiz quiz = new Quiz();
		quiz.setTitle("Java");
		List<Question> questions = Arrays.asList(question1, question2);
		quiz.setQuestions(questions);
		question1.setQuiz(quiz);
		question2.setQuiz(quiz);
		quizDao.save(quiz);
		return quizDao.findAll();

	}

}
