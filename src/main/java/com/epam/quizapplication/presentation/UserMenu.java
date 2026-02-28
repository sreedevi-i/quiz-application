package com.epam.quizapplication.presentation;

import java.util.InputMismatchException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.epam.quizapplication.exception.UserDoesNotExistException;
import com.epam.quizapplication.model.Quiz;
import com.epam.quizapplication.model.User;
import com.epam.quizapplication.service.QuizGenerationService;
import com.epam.quizapplication.service.QuizLibraryService;
import com.epam.quizapplication.service.UserService;
import com.epam.quizapplication.utility.Scanner;
@Component
public class UserMenu {
	@Autowired
	private UserService userService;
	@Autowired
	private QuizLibraryService quizService ;
	@Autowired
	private QuizGenerationService quizGenerateService;
	
	@Autowired
	private QuizGenerationMenu quizGenerationMenu;
	
	@Autowired
	private User user;
	private static final Logger LOGGER = LogManager.getLogger(UserMenu.class);
	private static final String NODATA = "NO DATA EXISTS WITH GIVEN INPUT !! TRY AGAIN !!!";

	@Autowired
     private MainMenu mainMenu;
	public void displaySignUpMenu() {
		try {

			LOGGER.info("Enter Your Name : ");
			String name = Scanner.getInstance().nextLine();
			LOGGER.info("Enter user name : ");
			String userName = Scanner.getInstance().nextLine();
			LOGGER.info("Enter Password : ");
			String password = Scanner.getInstance().nextLine();
			user.setName(name);
			user.setUserName(userName);
			user.setPassword(password);
			user.setRole("user");
			LOGGER.debug("{}", userService.registerUser(user));
		}  catch (InputMismatchException exception) {
			LOGGER.error(NODATA);
			Scanner.getInstance().nextLine();
			displaySignUpMenu();
		}

		mainMenu.displayWelcomeMenu();
	}

	public void displayLoginMenu() {

		LOGGER.info("---------------Login Menu---------------" + "\n Enter Role: \n 1. Admin\n 2. User");
		int role = Scanner.getInstance().nextInt();

		Scanner.getInstance().nextLine();
		LOGGER.info("Enter User Name");
		String userName = Scanner.getInstance().nextLine();
		LOGGER.info("Enter Password : ");
		String password = Scanner.getInstance().nextLine();
		try {
			switch (role) {
			case 1:
				user.setUserName(userName);
				user.setPassword(password);
				user.setRole("admin");
				break;
			case 2:
				user.setUserName(userName);
				user.setPassword(password);
				user.setRole("user");
				break;
			default:
				LOGGER.info("GIVE VALID DATA");
				break;

			}
			if (userService.checkCredentials(user)) {
				if (userService.checkAdmin(userName)) {
					displayAdminMenu();
				} else {
					displayUserMenu();
				}
			} else {
				LOGGER.error("INVALID LOGIN DATA !  TRY AGAIN !!");
				displayLoginMenu();
			}
		} catch (UserDoesNotExistException exception) {
			LOGGER.error("NO USER EXISTS WITH GIVEN DATA");
			mainMenu.displayWelcomeMenu();
		}

	}

	public void displayAdminMenu() {

		LOGGER.info("Enter your choice : " + "\n 1.Question Library \n 2.Quiz Library\n 3.Logout");
		int choice = Scanner.getInstance().nextInt();
		Scanner.getInstance().nextLine();
		switch (choice) {
		case 1:

			mainMenu.displayQuestionMenu();
			break;
		case 2:
			mainMenu.displayQuizMenu();
			break;
		case 3:
			mainMenu.displayWelcomeMenu();
			break;
		default:
			displayAdminMenu();
			break;
		}

	}

	public void displayUserMenu() {

		LOGGER.info("Enter Choice :\n 1.Take Quiz \n 2. Logout");
		int choice = Scanner.getInstance().nextInt();
		Scanner.getInstance().nextLine();

		switch (choice) {
		case 1:
			displayQuizGenerationMenu();
			break;
		case 2:
			mainMenu.displayWelcomeMenu();
			break;
		default:
			displayUserMenu();
			break;
		}

	}

	public void displayQuizGenerationMenu() {
		List<Quiz> quizes = quizGenerateService.findQuizes();
		quizes.forEach(q -> LOGGER.info(" Quiz ID : {} \n Name of Quiz : {} \n Topic of Quiz : {}", q.getId(),
				q.getTitle(), q.getTopic()));
		LOGGER.info("Enter ID of selected Quiz");
		int quizId = Scanner.getInstance().nextInt();
		Scanner.getInstance().nextLine();
		Quiz quiz = quizService.findById(quizId);
		quizGenerationMenu.startQuiz(quiz);
		displayUserMenu();
	}

}
