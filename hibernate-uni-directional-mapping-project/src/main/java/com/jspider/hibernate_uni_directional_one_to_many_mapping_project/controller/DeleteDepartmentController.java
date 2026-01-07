package com.jspider.hibernate_uni_directional_one_to_many_mapping_project.controller;

import com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dao.CollegeDepartmentDao;

public class DeleteDepartmentController {
	
public static void main(String[] args) {
		
		new CollegeDepartmentDao().deleteDepartmentByDepartmentIdDao(999);
	}

}
