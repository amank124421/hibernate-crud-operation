package com.jspider.hibernate_uni_directional_one_to_many_mapping_project.controller;

import java.util.Arrays;
import java.util.List;

import com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dao.CollegeDepartmentDao;
import com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dto.College;
import com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dto.Departments;

public class InsertCollegeDepartmentController {
	
	public static void main(String[] args) {
		Departments department1 = new Departments();
		department1.setId(111);
		department1.setName("CSE");
		department1.setHod("Nitesh");
		
		Departments department2 = new Departments();
		department2.setId(999);
		department2.setName("AI&ML");
		department2.setHod("Abhishek");
		
		List<Departments> departments = 
		Arrays.asList(department1,department2);
		College college = new College();
		college.setId(999933);
		college.setName("AKTU");
		college.setEmail("aktu@gmail.com");
		college.setAddress("Lucknow");
		college.setCollegrank(10);
		college.setDepartments(departments);
		new CollegeDepartmentDao().saveCollegeDepartmentDao(college);
		
	}

}
