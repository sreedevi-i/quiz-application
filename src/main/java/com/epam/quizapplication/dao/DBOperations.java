package com.epam.quizapplication.dao;

import java.util.List;

public interface DBOperations<T, U> {
	public T save(T obj);

	public T findById(U id);

	public List<T> findAll();

	public T delete(T obj);

	public T deleteById(U id);

	public T update(T t, String v);

}
