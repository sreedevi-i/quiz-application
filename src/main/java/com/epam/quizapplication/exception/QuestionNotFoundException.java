package com.epam.quizapplication.exception;

public class QuestionNotFoundException extends RuntimeException {
	public QuestionNotFoundException() {

	}

	public QuestionNotFoundException(String errorMessage) {
		super(errorMessage);
	}

}
