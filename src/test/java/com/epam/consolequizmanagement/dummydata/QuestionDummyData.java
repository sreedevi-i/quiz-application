package com.epam.consolequizmanagement.dummydata;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.epam.quizapplication.model.Options;
import com.epam.quizapplication.model.Question;

public class QuestionDummyData {
	private List<Question> questionList = new ArrayList<>();
	public Question question1;
	public Question question2;
	public Question question3;

	public QuestionDummyData() {
		List<Options> options = new ArrayList<>();
		options.add(new Options("1 byte"));
		options.add(new Options("2 bytes"));
		options.add(new Options("4 bytes"));
		options.add(new Options("8 bytes"));
		question1 = new Question(10, "what is size of int?", options, "b", "easy", "java");
		question2 = new Question(11, "what is size of float?", options, "c", "medium", "java");
		question3 = new Question(12, "what is size of double?", options, "d", "easy", "java");
		questionList.add(question1);
		questionList.add(question2);
		questionList.add(question3);
		List<Options> options2 = new ArrayList<>();
		options2.add(new Options("Java is a advanced programming language"));
		options2.add(new Options("It uses bytecode for execution"));
		options2.add(new Options("Class Compilation"));
		options2.add(new Options("All of the above"));
	}

	public List<Question> getQuestionList() {
		return questionList;
	}

	public void setQuestionList(List<Question> questionList) {
		questionList = questionList;
	}

	public Question getQuestion1() {
		return question1;
	}

	public Question getQuestion2() {
		return question2;
	}

	public List<Question> getTestQuestions() {

		question1.setSelectedAnswer("b");
		question2.setSelectedAnswer("a");
		question3.setSelectedAnswer("b");
		List<Question> questions = Arrays.asList(question1, question2, question3);
		return questions;
	}

	public List<Options> getOptions() {
		return question1.getOptions();
	}

}
