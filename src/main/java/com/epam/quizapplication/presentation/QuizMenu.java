package com.epam.quizapplication.presentation;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.model.Quiz;
import com.epam.quizapplication.service.QuestionLibraryService;
import com.epam.quizapplication.service.QuizLibraryService;
import com.epam.quizapplication.utility.Scanner;
@Component
public class QuizMenu implements Menu<String> {
	@Autowired
	private QuestionLibraryService questionLibraryService;
	@Autowired
	private QuizLibraryService quizLibraryService ;
	
	@Autowired
	private Quiz quiz;
	private static final Logger LOGGER = LogManager.getLogger(QuizMenu.class);

	@Override
	public String create() {

		LOGGER.info("Enter the name of the Quiz");
		String quizName = Scanner.getInstance().nextLine();
		LOGGER.info("Enter topic of Quiz");
		String quizTopic = Scanner.getInstance().nextLine();
		quiz.setTitle(quizName);
		quiz.setTopic(quizTopic);
		LOGGER.info("----------Avaialable questions for given topic are :------");
		List<Question> questionsByTopic = (questionLibraryService.findByTopic(quizTopic));
		int index = 1;
		for (Question question : questionsByTopic) {
			LOGGER.info("{} : {} ", index++, question.getQuestionName());
		}
		createHelper(quiz, questionsByTopic);
		quizLibraryService.add(quiz);
		return "Quiz added successfully !!";
	}

	@Override
	public String retrieve() {
		LOGGER.info("Enter choice \n'1.FIND BY ID  2.FIND ALL");
		int choice = Scanner.getInstance().nextInt();
		Scanner.getInstance().nextLine();
		Quiz quiz;
		int quizId;
		if (choice == 2) {
			LOGGER.info(quizLibraryService.findAll());
		} else {
			LOGGER.info("Enter ID of Quiz to be retrieved : ");
			quizId = Scanner.getInstance().nextInt();
			Scanner.getInstance().nextLine();
			quiz = (quizLibraryService.findById(quizId));
			LOGGER.info(quiz);
		}

		return "Quiz Found!";

	}

	@Override
	public String update() {
		LOGGER.info("Enter ID of Quiz to be updated : ");
		int quizId = Scanner.getInstance().nextInt();
		Scanner.getInstance().nextLine();
		LOGGER.info("-------------Update Quiz Title------------" + "\n Enter new Topic");
		String newTopic = Scanner.getInstance().nextLine();
		quizLibraryService.updateTopic(quizId, newTopic);
		return "Quiz topic updated successfully !!";
	}

	@Override
	public String delete() {
		LOGGER.info("------------Enter ID of Quiz to be Deleted----------------");
		int quizId = Scanner.getInstance().nextInt();
		Scanner.getInstance().nextLine();
		quizLibraryService.deleteById(quizId);
		return "Quiz Deleted Successfully !!";
	}

	public void createHelper(Quiz quiz, List<Question> questionsByTopic) {
		LOGGER.info("Enter number of questions selected");
		int numberOfQuestions = Scanner.getInstance().nextInt();
		for (int i = 0; i < numberOfQuestions; i++) {
			LOGGER.info("Enter choice  of selected  questions");
			int questionIndex = Scanner.getInstance().nextInt();
			Question question = questionsByTopic.get(questionIndex - 1);
			question.setQuiz(quiz);
			quiz.addQuestion(question);
		}
	}
}
