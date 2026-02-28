package com.epam.consolequizmanagement.dummydata;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.epam.quizapplication.model.Options;
import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.model.Quiz;

public class QuizDummyData {
	private List<Quiz> quizList = new ArrayList<>();
	public Quiz quiz;
	public Quiz quiz2;

	public Quiz getQuiz2() {
		return quiz2;
	}

	public void setQuiz2(Quiz quiz2) {
		this.quiz2 = quiz2;
	}

	public void setQuiz(Quiz quiz) {
		this.quiz = quiz;
	}

	public QuizDummyData() {
		List<Options> options1 = Arrays.asList(new Options("Java is a software"), new Options("Java is a hardware"),
				new Options("Java is object oriented programming language"),
				new Options("Java is a procedural programming language"));
		Question question1 = new Question(5, "What is java", options1, "C", "easy", "java");
		List<Options> options2 = Arrays.asList(new Options("Java is a advanced programming language"),
				new Options("It uses bytecode for execution"), new Options("Class Compilation"),
				new Options("All of the above"));
		Question question2 = new Question(6, "Why is java platform independent", options2, "B", "easy", "java");
		List<Question> questions = Arrays.asList(question1, question2);
		quiz = new Quiz(10, "Java", "java", questions);
		quizList.add(quiz);
		List<Options> options3 = Arrays.asList(new Options("1"), new Options("2"), new Options("4"), new Options("8"));
		Question question3 = new Question(7, "what is size of int?", options3, "C", "easy", "java");
		Question question4 = new Question(8, "what is size of long?", options3, "D", "easy", "java");
		List<Question> questions2 = Arrays.asList(question3, question4);
		quiz2 = new Quiz(11, "Java easy quiz", "java", questions2);

	}

	public List<Quiz> getQuizList() {
		return quizList;
	}

	public Quiz getQuiz() {
		return quiz;
	}

	public String getQuizTitle() {
		return quiz.getTitle();
	}

}
