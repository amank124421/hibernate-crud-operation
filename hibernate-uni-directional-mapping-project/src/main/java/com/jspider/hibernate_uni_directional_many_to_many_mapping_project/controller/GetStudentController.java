package com.jspider.hibernate_uni_directional_many_to_many_mapping_project.controller;

import com.jspider.hibernate_uni_directional_many_to_many_mapping_project.dao.StudentSubjectDao;
import com.jspider.hibernate_uni_directional_many_to_many_mapping_project.dto.Students;

public class GetStudentController {
	
	public static void maint(String[] args) {
		Students students=new StudentSubjectDao().getStudentsByIdDao(1001);
		
		
	}

}
