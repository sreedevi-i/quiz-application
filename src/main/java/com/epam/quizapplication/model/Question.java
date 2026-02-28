package com.epam.quizapplication.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Component
@Entity
@Table(name = "question")
public class Question {

	@Id
	@Column
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column
	private String questionName;
	@OneToMany(cascade = { CascadeType.MERGE,
			CascadeType.REFRESH }, mappedBy = "question", fetch = FetchType.EAGER, orphanRemoval = true)
	private List<Options> options = new ArrayList<>();
	@Column
	private String answer;
	@Column
	private String difficulty;
	@Column
	private String topic;
	@Column
	private String selectedAnswer;
	@Column
	private int marks;
	@ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.EAGER)
	public Quiz quiz;

	public Question() {
		super();
	}

	public Question(String title, List<Options> options, String answer, String difficulty, String topic) {
		this.questionName = title;
		this.options = options;
		this.answer = answer;
		this.difficulty = difficulty;
		this.topic = topic;

	}

	public Question(int id, String title, List<Options> options, String answer, String difficulty, String topic) {
		this(title, options, answer, difficulty, topic);
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public List<Options> getOptions() {
		return options;
	}

	public void setOptions(List<Options> options) {
		options.forEach(option -> option.setQuestion(this));
		this.options = options;
	}

	public Quiz getQuiz() {
		return quiz;
	}

	public String getSelectedAnswer() {
		return selectedAnswer;
	}

	public void setSelectedAnswer(String selectedAnswer) {
		this.selectedAnswer = selectedAnswer;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	public String getDifficulty() {
		return difficulty;
	}

	public void setDifficulty(String difficulty) {
		this.difficulty = difficulty;
	}

	public String getTopic() {
		return topic;
	}

	public String getQuestionName() {
		return questionName;
	}

	public void setQuestionName(String questionName) {
		this.questionName = questionName;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	public void setTopic(String topic) {
		this.topic = topic;
	}

	public void setQuiz(Quiz q) {
		this.quiz = q;
	}

	@Override
	public String toString() {
		return "\n ---Question--- \n Question Id : " + id + "\n Topic : " + topic + "\n Question Name : " + questionName
				+ "\n  Difficulty : " + difficulty + "\n Options : " + options + "\n Answer=" + answer + "\n Marks : "
				+ marks;
	}

}
