package com.epam.quizapplication.presentation;

public interface Menu<T> {
	public T create();

	public T retrieve();

	public T update();

	public T delete();

}
