package com.epam.quizapplication.exception;

public class QuizNotFoundException extends RuntimeException {
	public QuizNotFoundException() {

	}

	public QuizNotFoundException(String errorMessage) {
		super(errorMessage);
	}

}
