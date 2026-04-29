package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.config.Config;
import com.dao.StudentDAO;
import com.entity.Student;

public class ApplicationContextMain {

	public static void main(String[] args) { 
		ApplicationContext context = 
			    new AnnotationConfigApplicationContext(Config.class);
		
		StudentDAO studentDAO = context.getBean("studentDAO", StudentDAO.class);
//		studentDAO.saveStudent(new Student("Vijay", 55));
		Student student = studentDAO.getStudent(1);
		System.out.println(student);
		

	}

}
