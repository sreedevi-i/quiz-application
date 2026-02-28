package com.epam.quizapplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.epam.quizapplication.dao.DBOperations;
import com.epam.quizapplication.exception.QuestionNotFoundException;
import com.epam.quizapplication.model.Question;
@Component
public class QuestionLibraryService {
	@Autowired
	private DBOperations<Question, Integer> questionDao ;

	public Question add(Question question) {

		return Optional.ofNullable(questionDao.save(question)).orElseThrow(QuestionNotFoundException::new);
	}

	public Question findById(int questionId) {

		return Optional.ofNullable(questionDao.findById(questionId)).orElseThrow(QuestionNotFoundException::new);
	}

	public List<Question> findAll() {
		return Optional.ofNullable(questionDao.findAll()).orElseThrow(QuestionNotFoundException::new);
	}

	public Question deleteById(int questionId) {
		Question question = findById(questionId);
		return Optional.ofNullable(questionDao.delete(question)).orElseThrow(QuestionNotFoundException::new);
	}

	public Question updateTopic(int questionId, String newTopic) {
		Question question = questionDao.findById(questionId);
		return Optional.ofNullable(questionDao.update(question, newTopic)).orElseThrow(QuestionNotFoundException::new);
	}

	public List<Question> findByTopic(String topic) {
		List<Question> questions = questionDao.findAll();
		questions = questions.stream().filter(q -> q.getTopic().equalsIgnoreCase(topic)).toList();
		return Optional.ofNullable(questions).orElseThrow(QuestionNotFoundException::new);
	}

	public int calculateScore(List<Question> questions) {
		QuestionLibraryService questionLibraryService = new QuestionLibraryService();
//		return questions.stream().mapToInt(questionLibraryService::findMarks).sum();
		return questions.stream().filter(q -> q.getAnswer().equalsIgnoreCase(q.getSelectedAnswer()))
		.mapToInt(q -> questionLibraryService.findMarks(q)).sum();

	}

	public int findMarks(Question question) {
		int marks = 0;
		if (question.getDifficulty().equalsIgnoreCase("easy")) {
			marks = 2;
		} else if (question.getDifficulty().equalsIgnoreCase("medium")) {
			marks = 3;
		} else {
			marks = 5;
		}
		return marks;
	}

}
