package com.epam.quizapplication.presentation;

import java.util.Arrays;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.epam.quizapplication")
public class Main {
	private static final Logger LOGGER = LogManager.getLogger(Main.class);

	public static void main(String[] args) {
		LOGGER.info("--Welcome to quiz application--");
		ApplicationContext context = new AnnotationConfigApplicationContext(Main.class);
		
		String[] beans = context.getBeanDefinitionNames();
        Arrays.sort(beans);
        for (String bean : beans) 
        {
            System.out.println(bean + " of Type :: " + context.getBean(bean).getClass());
        }
       
		MainMenu menu = context.getBean(MainMenu.class);

		menu.displayWelcomeMenu();

	}

}
