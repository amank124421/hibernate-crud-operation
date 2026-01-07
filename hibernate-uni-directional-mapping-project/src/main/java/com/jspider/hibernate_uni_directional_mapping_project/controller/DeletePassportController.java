package com.jspider.hibernate_uni_directional_mapping_project.controller;

import com.jspider.hibernate_uni_directional_mapping_project.dao.PersonPassportDao;

public class DeletePassportController {
	
	public static void main(String[] args) {
			
			boolean b=new PersonPassportDao().deletePassportByPassportIdDao(78899);
			
			String msg=b?"deleted":"given id noe found or check with your code";
			
			System.out.println(msg);
		}

}
