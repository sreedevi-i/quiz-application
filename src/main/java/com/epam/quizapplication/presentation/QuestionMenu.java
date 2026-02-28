package com.epam.quizapplication.presentation;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.epam.quizapplication.model.Options;
import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.service.QuestionLibraryService;
import com.epam.quizapplication.utility.Scanner;
@Component
public class QuestionMenu implements Menu<String> {
	@Autowired
	private QuestionLibraryService questionLibraryService;
@Autowired
private Question question;

@Autowired
@Qualifier("options")
private Options option1;
@Autowired
@Qualifier("options")
private Options option2;
@Autowired
@Qualifier("options")
private Options option3;
@Autowired
@Qualifier("options")
private Options option4;

	private static final Logger LOGGER = LogManager.getLogger(QuestionMenu.class);

	@Override
	public String create() {
		LOGGER.info("Enter number of Questions : ");
		int n = Scanner.getInstance().nextInt();
		Scanner.getInstance().nextLine();

		for (int i = 0; i < n; i++) {
			createHelper();
		}
		return "Question Added Successfully !!";
	}

	@Override
	public String retrieve() {
		String result = "Question not found ";
		LOGGER.info("Enter Choice \n 1. Retrieve By ID \n 2. Retrieve By Topic \n 3. Retrieve All Questions");
		int choice = Scanner.getInstance().nextInt();
		Scanner.getInstance().nextLine();
		if (choice == 1) {

			LOGGER.info("Enter ID of question : ");
			int questionId = Scanner.getInstance().nextInt();
			Scanner.getInstance().nextLine();
			LOGGER.info(questionLibraryService.findById(questionId));
			result = "Question Found";

		} else if (choice == 2) {
			LOGGER.info("Enter topic of question :  ");
			String questionTopic = Scanner.getInstance().nextLine();
			LOGGER.info(questionLibraryService.findByTopic(questionTopic));
			result = "Questions by topic found ";
		} else if (choice == 3) {
			LOGGER.info(questionLibraryService.findAll());
			result = "Questions  found ";

		}
		return result;

	}

	@Override
	public String update() {

		LOGGER.info("Enter ID of Question to Update");
		int questionId = Scanner.getInstance().nextInt();
		Scanner.getInstance().nextLine();
		LOGGER.info("Enter new topic: ");
		String newTopic = Scanner.getInstance().nextLine();
		questionLibraryService.updateTopic(questionId, newTopic);
		return "Topic Updated Successfully";
	}

	@Override
	public String delete() {
		LOGGER.info("Enter ID of the question to delete : ");
		int questionId = Scanner.getInstance().nextInt();
		Scanner.getInstance().nextLine();
		questionLibraryService.deleteById(questionId);
		return "Question deleted Successfully !!";
	}

	public void createHelper() {
		LOGGER.info("Enter Question title");
		String title = Scanner.getInstance().nextLine();
		LOGGER.info("Enter Question topic");
		String topic = Scanner.getInstance().nextLine();
		LOGGER.info("Enter Question difficulty");
		String difficulty = Scanner.getInstance().nextLine();
		LOGGER.info("Enter 4 Options:");
		List<Options> options = new ArrayList<>();
//		for (int j = 0; j < 4; j++) {
			LOGGER.info("Enter Option:  ");
			String choice = Scanner.getInstance().nextLine();
			option1.setOption(choice);
			options.add(option1);
			choice = Scanner.getInstance().nextLine();
			option2.setOption(choice);
			options.add(option2);
			choice = Scanner.getInstance().nextLine();
			option3.setOption(choice);
			
			options.add(option3);
			choice = Scanner.getInstance().nextLine();
			option4.setOption(choice);
			options.add(option4);
		LOGGER.info("Enter Answer Option either A (or) B (or) C (or) D :");
		String answer = Scanner.getInstance().nextLine();
	  //  question = new Question(title, options, answer, difficulty, topic);
		question.setOptions(options);
		question.setAnswer(answer);
		question.setQuestionName(title);
		question.setDifficulty(difficulty);
		question.setTopic(topic);
		question.setMarks(questionLibraryService.findMarks(question));
		questionLibraryService.add(question);
	}

}
