package com.epam.consolequizmanagement.dao;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.BDDMockito.given;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.epam.consolequizmanagement.dummydata.QuizDummyData;
import com.epam.quizapplication.dao.QuizDao;
import com.epam.quizapplication.model.Question;
import com.epam.quizapplication.model.Quiz;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

@ExtendWith(value = MockitoExtension.class)
class QuizDaoTest {
	@InjectMocks
	private QuizDao quizDao;
	@Mock
	private EntityManagerFactory factory;
	@Mock
	private EntityTransaction entityTransaction;
	@Mock
	private EntityManager entityManager;
	@Mock
	private TypedQuery<Quiz> typedQuery;

	private Quiz quiz;
	private QuizDummyData quizDummy = new QuizDummyData();

	@BeforeEach
	void setup() {
		given(factory.createEntityManager()).willReturn(entityManager);
		quiz = quizDummy.getQuiz();

	}

	@Test
	void testSave() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		assertThat(quizDao.save(quiz), is(quiz));
	}

	@Test
	void testFind() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		given(entityManager.find(Quiz.class, quiz.getId())).willReturn(quiz);
		assertThat(quizDao.findById(quiz.getId()), is(quiz));
		given(entityManager.createQuery("select quiz from Quiz quiz", Quiz.class)).willReturn(typedQuery);
		assertNotNull(quizDao.findAll());

	}

	@Test
	void testUpdate() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		assertThat(quizDao.update(quiz, "java 8"), is(quiz));
	}

	@Test
	void testDelete() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		given(entityManager.find(Quiz.class, quiz.getId())).willReturn(quiz);
		assertThat(quizDao.delete(quiz), is(quiz));
		assertThat(quizDao.deleteById(quiz.getId()), is(quiz));
	}

}
