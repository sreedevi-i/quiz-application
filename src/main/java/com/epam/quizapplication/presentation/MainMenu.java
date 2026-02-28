package com.epam.quizapplication.presentation;

import java.util.InputMismatchException;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.epam.quizapplication.exception.QuestionNotFoundException;
import com.epam.quizapplication.exception.QuizNotFoundException;
import com.epam.quizapplication.utility.Scanner;

@Component
public class MainMenu {
	@Autowired
	private UserMenu userMenu;

	@Autowired
	private Menu questionMenu;

	@Autowired
	private Menu quizMenu;
	
	String invalidInput = "NO DATA EXISTS WITH GIVEN INPUT !! TRY AGAIN !!!";
	private static final Logger LOGGER = LogManager.getLogger(MainMenu.class);

	public void displayWelcomeMenu() {
		
		try {
			LOGGER.info("--Enter your choice :-- \n 1.Sign Up \n 2.Login");
			int choice = Scanner.getInstance().nextInt();
			Scanner.getInstance().nextLine();
			if (choice == 1) {
				userMenu.displaySignUpMenu();
			} else if (choice == 2) {
				userMenu.displayLoginMenu();
			}
		} catch (InputMismatchException exception) {
			Scanner.getInstance().nextLine();
			LOGGER.error(invalidInput);
			displayWelcomeMenu();
		}
	}

	public void displayQuestionMenu() {
		try {

			LOGGER.info(" 1. Create Question \n 2. Retrieve Question \n 3. Update Question "
					+ "\n 4. Delete Question \n 5. Quiz Menu\n 6. Logout");
			int choice = Scanner.getInstance().nextInt();
			Scanner.getInstance().nextLine();
			switch (choice) {
			case 1:
				LOGGER.debug("{}", questionMenu.create());
				break;
			case 2:
				LOGGER.debug("{}", questionMenu.retrieve());
				break;
			case 3:
				LOGGER.debug("{}", questionMenu.update());
				break;
			case 4:
				LOGGER.debug("{}", questionMenu.delete());
				break;
			case 5:
				displayQuizMenu();
				break;
			case 6:
				displayWelcomeMenu();
				break;
			default:
				displayQuestionMenu();
				break;
			}
		} catch (QuestionNotFoundException exception) {
			LOGGER.error("NO QUESTION FOUND");
			displayQuestionMenu();
		} catch (InputMismatchException exception) {
			Scanner.getInstance().nextLine();
			LOGGER.error(invalidInput);
			displayQuestionMenu();
		}
		displayQuestionMenu();

	}

	public void displayQuizMenu() {
		try {

			LOGGER.info(
					" 1. Create Quiz \n 2. Retrieve Quiz \n 3. Update Quiz \n 4. Delete Quiz\n 5. Question Library \n 6. Logout");
			int choice = Scanner.getInstance().nextInt();
			Scanner.getInstance().nextLine();
			switch (choice) {
			case 1:

				LOGGER.debug("{}", quizMenu.create());
				displayQuizMenu();
				break;
			case 2:
				LOGGER.debug("{}", quizMenu.retrieve());
				displayQuizMenu();
				break;
			case 3:
				LOGGER.log(Level.DEBUG, "Result : {}", quizMenu.update());
				displayQuizMenu();
				break;
			case 4:
				LOGGER.debug("{}", quizMenu.delete());
				displayQuizMenu();
				break;
			case 5:
				displayQuestionMenu();
				break;
			case 6:
				displayWelcomeMenu();
				break;
			default:
				displayQuizMenu();
				break;

			}
		} catch (QuizNotFoundException exception) {
			LOGGER.error("NO QUIZ FOUND");
			displayQuizMenu();
		} catch (InputMismatchException exception) {
			Scanner.getInstance().nextLine();
			LOGGER.error(invalidInput);
			displayQuizMenu();
		}

	}

}
