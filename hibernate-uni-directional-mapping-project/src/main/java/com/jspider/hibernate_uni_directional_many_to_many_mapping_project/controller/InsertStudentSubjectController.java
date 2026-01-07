package com.jspider.hibernate_uni_directional_many_to_many_mapping_project.controller;

import java.util .List;
import java.util.Arrays;

import javax.security.auth.Subject;

import com.jspider.hibernate_uni_directional_many_to_many_mapping_project.dao.StudentSubjectDao;
import com.jspider.hibernate_uni_directional_many_to_many_mapping_project.dto.Students;
import com.jspider.hibernate_uni_directional_many_to_many_mapping_project.dto.Subjects;

public class InsertStudentSubjectController {
	
public static void main(String[] args) {
		
		Subjects subjects1 = new Subjects();
		subjects1.setId(123);
		subjects1.setName("JAVA");
		subjects1.setAuthor("JAMES");
		
		Subjects subjects2 = new Subjects();
		subjects2.setId(124);
		subjects2.setName("REACT-JS");
		subjects2.setAuthor("Ramesh");
	
		List<Subjects> subjects = Arrays.asList(subjects1,subjects2);
		
		Students students1 = new Students();
		students1.setId(1001);
		students1.setName("Arun");
		students1.setEmail("jaiswalarun@gmail.com");
		students1.setSubjects(subjects);
		
		Students students2 = new Students();
		students2.setId(1002);
		students2.setName("Amit");
		students2.setEmail("amit123@gmail.com");
		students2.setSubjects(subjects);
		
		Students students3 = new Students();
		students3.setId(1003);
		students3.setName("xyz");
		students3.setEmail("xyz@gmail.com");
		students3.setSubjects(subjects);
		
		List<Students> students = Arrays.asList(students1,students2,students3);
		
		new StudentSubjectDao().saveStudentsDao(students);
	}

}
