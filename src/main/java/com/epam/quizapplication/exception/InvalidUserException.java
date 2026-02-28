package com.epam.quizapplication.exception;

public class InvalidUserException extends Exception {
	public InvalidUserException() {
		super();
	}

	public InvalidUserException(String errorMessage) {
		super(errorMessage);
	}

}
