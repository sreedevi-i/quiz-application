package com.epam.quizapplication.exception;

public class UserDoesNotExistException extends RuntimeException {
	public UserDoesNotExistException() {
		super();
	}

	public UserDoesNotExistException(String errorMessage) {
		super(errorMessage);
	}

}
