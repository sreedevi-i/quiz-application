package com.epam.quizapplication.factory;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.epam.quizapplication.presentation.Menu;
import com.epam.quizapplication.presentation.QuestionMenu;
import com.epam.quizapplication.presentation.QuizMenu;
@Component
public class CrudFactory {
	private Map<String, Menu> crudMap = new HashMap<>();
//QuestionMenu questionMenu = new Questionmenu();
	@Autowired
	QuestionMenu questionMenu;
	public CrudFactory() {
		crudMap.put("question", questionMenu);
		crudMap.put("quiz", new QuizMenu());

	} 

	public Menu getCrudObject(String operation) {
		return crudMap.get(operation);
	}

}
