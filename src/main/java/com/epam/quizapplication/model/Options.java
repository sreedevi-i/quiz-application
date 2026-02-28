package com.epam.quizapplication.model;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@Entity
@Table(name = "optionvalues")
public class Options {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String optionValue;
	@ManyToOne
	private Question question;

	public Options(String string) {
		super();
		this.optionValue = string;

	}

	public Options() {
		super();
	}

	public String getOption() {
		return optionValue;
	}

	public Question getQuestion() {
		return question;
	}

	public void setQuestion(Question question) {
		this.question = question;
	}

	public void setOption(String option) {
		this.optionValue = option;
	}

	@Override
	public String toString() {
		return optionValue;
	}

}
