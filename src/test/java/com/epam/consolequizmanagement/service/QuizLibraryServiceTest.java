package com.epam.consolequizmanagement.service;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.epam.consolequizmanagement.dummydata.QuizDummyData;
import com.epam.quizapplication.dao.QuestionDao;
import com.epam.quizapplication.dao.QuizDao;
import com.epam.quizapplication.exception.QuizNotFoundException;
import com.epam.quizapplication.model.Quiz;
import com.epam.quizapplication.service.QuizLibraryService;

@TestMethodOrder(OrderAnnotation.class)
@ExtendWith(MockitoExtension.class)
class QuizLibraryServiceTest {
	private QuizDummyData quizDummyData;
	private Quiz quiz;
	private List<Quiz> quizList;

	@InjectMocks
	private QuizLibraryService quizService;
	@Mock
	private QuizDao quizDao;

	@Mock
	private QuestionDao questionDao;

	@BeforeEach
	void setup() {
		quizDummyData = new QuizDummyData();
		quiz = quizDummyData.getQuiz();
		quizList = quizDummyData.getQuizList();

	}

	@Test
	@Order(1)
	void createTest() {
		Quiz quiz = quizDummyData.getQuiz();
		given(quizDao.save(quiz)).willReturn(quiz).willReturn(null);
		assertThat(quizService.add(quiz), is(quiz));
		assertThrows(QuizNotFoundException.class, () -> quizService.add(quiz));
	}

	@Test
	@Order(2)
	void retrieveTest() {
		given(quizDao.findById(1)).willReturn(quiz);
		given(quizDao.findById(30)).willReturn(null);
		given(quizDao.findAll()).willReturn(quizList);
		assertThat(quizService.findById(1), is(quiz));
		assertThrows(QuizNotFoundException.class, () -> quizService.findById(30));
		assertThat(quizService.findAll(), is(quizList));
//		given(quizService.findByTopic(quiz.getTopic())).willReturn(quiz);
//		assertThat(quizService.findByTopic(quiz.getTopic()), is(quiz));
	}

	@Test
	@Order(3)
	void updateTest() {
		String newTopic = "Java easy";
		given(quizDao.findById(1)).willReturn(quiz);
		given(quizDao.findById(30)).willReturn(null);
		given(quizDao.update(quiz, newTopic)).willReturn(quiz);
		assertThat(quizService.updateTopic(1, newTopic), is(quiz));
		assertThrows(QuizNotFoundException.class, () -> quizService.updateTopic(30, newTopic));
		verify(quizDao).update(any(), anyString());

	}

	@Test
	@Order(5)
	void deleteTest() {
		given(quizDao.findById(1)).willReturn(quiz).willReturn(null);
		given(quizDao.delete(quiz)).willReturn(quiz);
		assertThat(quizService.deleteById(1), is(quiz));
		assertThrows(QuizNotFoundException.class, () -> quizService.deleteById(1));
		verify(quizDao).delete(any());
	}

	@Test
	@Order(6)
	void getQuizTest() {
		// given(quizService.getQuizWhenQuizListIsEmpty()).willReturn(quiz);
		given(quizDao.findAll()).willReturn(quizList);
		assertThat(quizService.checkQuizAvailability(), is(true));
		given(questionDao.save(any())).willReturn(any());
		assertEquals(quizList, quizService.getQuizWhenQuizListIsEmpty());
//		given(quizService.checkQuizAvailability()).willReturn(true).willReturn(false);
//		assertTrue(quizService.checkQuizAvailability());
//		assertFalse(quizService.checkQuizAvailability());
	}
}
