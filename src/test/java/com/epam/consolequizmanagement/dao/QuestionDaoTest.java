package com.epam.consolequizmanagement.dao;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.BDDMockito.given;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.epam.consolequizmanagement.dummydata.QuestionDummyData;
import com.epam.quizapplication.dao.QuestionDao;
import com.epam.quizapplication.model.Question;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

@ExtendWith(value = MockitoExtension.class)
class QuestionDaoTest {
	@InjectMocks
	private QuestionDao questionDao;
	@Mock
	private EntityManagerFactory factory;
	@Mock
	private EntityTransaction entityTransaction;
	@Mock
	private EntityManager entityManager;
	@Mock
	private TypedQuery<Question> typedQuery;
	private Question question;
	private QuestionDummyData questionDummy = new QuestionDummyData();

	@BeforeEach
	void setup() {
		given(factory.createEntityManager()).willReturn(entityManager);
		question = questionDummy.getQuestion1();

	}

	@Test
	void testSave() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		assertThat(questionDao.save(question), is(question));
	}

	@Test
	void testFind() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		given(entityManager.find(Question.class, question.getId())).willReturn(question);
		assertThat(questionDao.findById(question.getId()), is(question));
		given(entityManager.createQuery("select question from Question question", Question.class))
				.willReturn(typedQuery);
		assertNotNull(questionDao.findAll());

	}

	@Test
	void testUpdate() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		assertThat(questionDao.update(question, "java 8"), is(question));
	}

	@Test
	void testDelete() {
		given(entityManager.getTransaction()).willReturn(entityTransaction);
		given(entityManager.find(Question.class, question.getId())).willReturn(question);
		assertThat(questionDao.delete(question), is(question));
		assertThat(questionDao.deleteById(question.getId()), is(question));
	}

}
