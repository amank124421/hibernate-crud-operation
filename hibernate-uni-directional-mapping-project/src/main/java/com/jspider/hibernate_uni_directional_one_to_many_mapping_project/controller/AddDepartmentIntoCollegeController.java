package com.jspider.hibernate_uni_directional_one_to_many_mapping_project.controller;

import java.util.List;

import com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dao.CollegeDepartmentDao;
import com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dto.College;

public class AddDepartmentIntoCollegeController {
	
public static void main(String[] args) {
		
		List<College> colleges=new CollegeDepartmentDao().fetchCollegeByNameDao("AKTU");
		
		for (College college : colleges) {
			System.out.println(college);
		}
	}

}
