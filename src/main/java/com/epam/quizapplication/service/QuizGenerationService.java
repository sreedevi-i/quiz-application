package com.epam.quizapplication.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.epam.quizapplication.dao.QuizDao;
import com.epam.quizapplication.model.Options;
import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.model.Quiz;
@Component
public class QuizGenerationService {
	@Autowired
	private QuizDao quizDao;
	
	@Autowired
	@Qualifier("questionLibraryService")
	private QuestionLibraryService questionLibraryService ;
	
	@Autowired
	private QuizLibraryService quizLibraryService ;

	public List<Quiz> findQuizes() {
		List<Quiz> quizes = quizDao.findAll();

		if (quizes.isEmpty()) {
			quizes.addAll(quizLibraryService.getQuizWhenQuizListIsEmpty());
		}
		return quizes;

	}

	public int calculateMarks(Question question, String answer) {
		int marks = 0;
		if (question.getAnswer().equals(answer)) {
			marks = questionLibraryService.findMarks(question);
		}
		return marks;

	}

	public String getAnswerString(Question question, String answer) {

		StringBuilder result = new StringBuilder();
		String option;
		List<Options> options = question.getOptions();
		if (answer.equalsIgnoreCase("A")) {
			option = "A. ";
			result.append(option);
			result.append(options.get(0));
		} else if (answer.equalsIgnoreCase("B")) {
			option = "B. ";
			result.append(option);
			result.append(options.get(1));
		} else if (answer.equalsIgnoreCase("C")) {
			option = "C. ";
			result.append(option);
			result.append(options.get(2));
		} else {
			option = "D. ";
			result.append(option);
			result.append(options.get(3));
		}
		return result.toString();
	}

	public int calculateResult(List<Question> questions) {
            return questionLibraryService.calculateScore(questions);
	}

	public List<Question> findWrongAnswerQuestions(List<Question> questions) {
		List<Question> wrongAnswerQuestions = new ArrayList<>();
		questions.forEach(q -> {
			if (!q.getSelectedAnswer().equals(q.getAnswer()))
				wrongAnswerQuestions.add(q);
		});
		return wrongAnswerQuestions;

	}

	public String displayCorrectAnswers(List<Question> questions) {

		List<Question> wrongAnswerQuestions = findWrongAnswerQuestions(questions);
		StringBuilder result = new StringBuilder();
		if (!wrongAnswerQuestions.isEmpty())
			result.append("Questions you got wrong : \n");
		wrongAnswerQuestions.forEach(q -> {
			result.append(q.getQuestionName() + "\n");
			result.append("Selected Answer\n");
			result.append(getAnswerString(q, q.getSelectedAnswer()));
			result.append("\nCorrect Answer is :\n");
			result.append(getAnswerString(q, q.getAnswer()) + "\n");
		});
		return result.toString();

	}

}
