package com.epam.consolequizmanagement.service;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.BDDMockito.given;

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

import com.epam.consolequizmanagement.dummydata.QuestionDummyData;
import com.epam.quizapplication.dao.QuestionDao;
import com.epam.quizapplication.exception.QuestionNotFoundException;
import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.service.QuestionLibraryService;

@TestMethodOrder(OrderAnnotation.class)
@ExtendWith(MockitoExtension.class)
class QuestionLibraryServiceTest {
	private QuestionDummyData questionDummyData;
	private List<Question> questionList;
	private Question question1;
	private Question question2;

	@InjectMocks
	private QuestionLibraryService questionLibraryService;

	@Mock
	private QuestionDao questionDao;

	@BeforeEach
	void setup() {
		// when(managerFactory.createEntityManager()).thenReturn(entityManager);
		questionDummyData = new QuestionDummyData();
		question1 = questionDummyData.question1;
		question2 = questionDummyData.question2;
		questionList = questionDummyData.getQuestionList();
	}

	@Test
	@Order(1)
	void questionCreation() {
		// given(entityManager.getTransaction()).willReturn(transaction);
		given(questionDao.save(question1)).willReturn(question1).willReturn(null);
		assertThat(questionLibraryService.add(question1), is(question1));
		assertThrows(QuestionNotFoundException.class, () -> questionLibraryService.add(question1));
	}

	@Test
	@Order(2)
	void questionRetrieve() {
		given(questionDao.findById(1)).willReturn(question2);
		given(questionDao.findAll()).willReturn(questionList);
		given(questionDao.findById(30)).willReturn(null);
		assertThat(questionLibraryService.findById(1), is(question2));
		assertThat(questionLibraryService.findAll(), is(questionList));
		assertThat(questionLibraryService.findByTopic("java"), is(questionList));
		assertThrows(QuestionNotFoundException.class, () -> questionLibraryService.findById(30));
	}

	@Test
	@Order(3)
	void questionUpdate() {
		String newTopic = "design";
		given(questionDao.findById(1)).willReturn(question1);
		given(questionDao.findById(30)).willReturn(null);
		given(questionDao.update(question1, newTopic)).willReturn(question1);
		assertThat(questionLibraryService.updateTopic(1, newTopic), is(question1));
		assertThrows(QuestionNotFoundException.class, () -> questionLibraryService.updateTopic(30, newTopic));
	}

	@Test
	@Order(4)
	void questionDelete() {
		given(questionDao.findById(10)).willReturn(question1);
		given(questionDao.delete(question1)).willReturn(question1).willThrow(QuestionNotFoundException.class);
		assertThat(questionLibraryService.deleteById(10), is(question1));
		assertThrows(QuestionNotFoundException.class, () -> questionLibraryService.deleteById(1));

	}

	@Test
	@Order(7)
	void marksTest() {
		assertEquals(2, questionLibraryService.findMarks(question1));
		question1.setDifficulty("medium");
		assertEquals(3, questionLibraryService.findMarks(question1));
		question1.setDifficulty("hard");
		assertEquals(5, questionLibraryService.findMarks(question1));
		assertNotNull( questionLibraryService.calculateScore(questionList));
	}

}
