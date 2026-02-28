package com.epam.quizapplication.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Component;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Component
@Entity
@Table(name = "quiz")
public class Quiz {

	public Quiz() {
		super();
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "title")
	private String title;
	@Column
	private String topic;

	@OneToMany(cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
	@JoinColumn(name = "quiz_id")
	List<Question> questions = new ArrayList<>();

	public Quiz(String title, List<Question> questions) {
		super();
		this.title = title;
		this.questions = questions;

	}

	public Quiz(String title, String topic) {
		this.title = title;
		this.topic = topic;

	}

	public Quiz(int id, String title, String topic, List<Question> questions) {
		this(title, topic, questions);
		this.id = id;
	}

	public Quiz(String title, String topic, List<Question> questions) {

		this.title = title;
		this.topic = topic;
		this.questions = questions;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public boolean setTitle(String title) {
		this.title = title;
		return true;
	}

	public String getTopic() {
		return topic;
	}

	public void setTopic(String topic) {
		this.topic = topic;
	}

	public List<Question> getQuestions() {
		return questions;
	}

	public void addQuestion(Question question) {
		questions.add(question);
	}

	public void setQuestions(List<Question> questions) {

		questions.forEach(question -> question.setQuiz(this));
		this.questions = questions;
	}

	public void removeQuestion(Question question) {
		questions.remove(question);
	}
	

	@Override
	public int hashCode() {
		return Objects.hash(id, questions, title, topic);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Quiz other = (Quiz) obj;
		return id == other.id && Objects.equals(questions, other.questions) && Objects.equals(title, other.title)
				&& Objects.equals(topic, other.topic);
	}

	@Override
	public String toString() {
		return "\n----------------Quiz:----------------" + " \n Title of Quiz =" + title
				+ "\n  Questions of the quiz : " + questions;
	}
	

}
