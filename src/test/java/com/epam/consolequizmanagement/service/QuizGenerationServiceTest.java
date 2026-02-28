package com.epam.consolequizmanagement.service;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.BDDMockito.given;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.epam.consolequizmanagement.dummydata.QuestionDummyData;
import com.epam.consolequizmanagement.dummydata.QuizDummyData;
import com.epam.quizapplication.dao.QuizDao;
import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.model.Quiz;
import com.epam.quizapplication.service.QuestionLibraryService;
import com.epam.quizapplication.service.QuizGenerationService;
@ExtendWith(MockitoExtension.class)
class QuizGenerationServiceTest {
	private List<Quiz> quizList;
	private QuizDummyData quizMock;
	private QuestionDummyData questionMock;
	private Quiz quiz;

	@InjectMocks
	private QuizGenerationService quizGenerationService;
	
	@Mock
	private QuestionLibraryService questionLibraryService;
	
	@Mock
	private QuizDao quizDao;

	@BeforeEach
	public void setup() {
		quizMock = new QuizDummyData();
		questionMock = new QuestionDummyData();
		quizList = quizMock.getQuizList();
	}

	@Test
	@Order(1)
	void findTest() {
		given(quizDao.findAll()).willReturn(quizList);
	//	given(quizGenerationService.findQuizes()).willReturn(quizList);
	//	assertThat(quizGenerationService.findQuizes(),is(quizList));
		assertThat(quizGenerationService.findQuizes(),is(quizList));
	}

	@Test
	@Order(2)
	void answerGenerationTest() {
		Question question = questionMock.question3;
//		given(quizGenerationService.calculateMarks(question, "B")).willReturn(2);
//		given(quizGenerationService.calculateMarks(question, "A")).willReturn(0);
	//	question.setSelectedAnswer("B");
		given( questionLibraryService.findMarks(question)).willReturn(2).willReturn(0);
		assertEquals(2, quizGenerationService.calculateMarks(question, "d"));
		assertNotEquals(3, quizGenerationService.calculateMarks(question, "A"));
//		given(quizGenerationService.getAnswerString(question, "A"))
//				.willReturn("A. Java is a advanced programming language");
//		assertEquals("A. Java is a advanced programming language",
//				quizGenerationService.getAnswerString(question, "A"));
//		assertNotEquals("A", quizGenerationService.getAnswerString(question, "A"));

	}

	@Test
	@Order(3)
	void answerValidationTest() {
		List<Question> questions = questionMock.getTestQuestions();
		given(questionLibraryService.calculateScore(questions)).willReturn(2);
	//	given(quizGenerationService.calculateResult(questions)).willReturn(2);
		assertEquals(2, quizGenerationService.calculateResult(questions));
		List<Question> wrongAnswerQuestions = Arrays.asList(questions.get(1), questions.get(2));
	//	given(quizGenerationService.findWrongAnswerQuestions(questions)).willReturn(wrongAnswerQuestions);
		assertEquals(wrongAnswerQuestions, quizGenerationService.findWrongAnswerQuestions(questions));
		String result = "Questions you got wrong : \n" + "what is size of float?\n" + "Selected Answer\n"
				+ "A. 1 byte\n" + "Correct Answer is :\n" + "C. 4 bytes\n" + "what is size of double?\n"
				+ "Selected Answer\n" + "B. 2 bytes\n" + "Correct Answer is :\n" + "D. 8 bytes\n";
	//	given(quizGenerationService.displayCorrectAnswers(questions)).willReturn(result);
		assertEquals(result, quizGenerationService.displayCorrectAnswers(questions));
	}

}
