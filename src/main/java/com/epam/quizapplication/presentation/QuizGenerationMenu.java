package com.epam.quizapplication.presentation;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.epam.quizapplication.model.Options;
import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.model.Quiz;
import com.epam.quizapplication.service.QuestionLibraryService;
import com.epam.quizapplication.service.QuizGenerationService;
import com.epam.quizapplication.utility.Scanner;
@Component
public class QuizGenerationMenu {

	 @Autowired
	 @Qualifier("questionLibraryService")
    private QuestionLibraryService questionLibraryService = new QuestionLibraryService();
	@Autowired
	private QuizGenerationService quizGenerateService = new QuizGenerationService();
	private static final Logger LOGGER = LogManager.getLogger(QuizGenerationMenu.class);

	public void startQuiz(Quiz quiz) {
		List<Question> quizQuestionList = quiz.getQuestions();
		int quizMarks = questionLibraryService.calculateScore(quizQuestionList);
		quizQuestionList.forEach(question -> {
			LOGGER.info(question.getQuestionName());
			List<Options> options = question.getOptions();
			LOGGER.info(
					"Select your answer from given options : \n A. {}   \n B. {}  \n C. {}  \n D. {}  \n Enter your answer",
					options.get(0), options.get(1), options.get(2), options.get(3));

			question.setSelectedAnswer(Scanner.getInstance().nextLine());

		});
		LOGGER.info(
				"-----------THANK YOU FOR TAKING THE QUIZ----------\n-----------FIND YOUR RESULTS BELOW : ----------\n Marks Scored : {}   /  {} \n ",
				quizGenerateService.calculateResult(quizQuestionList), quizMarks);
		LOGGER.info(quizGenerateService.displayCorrectAnswers(quiz.getQuestions()));

	}
}