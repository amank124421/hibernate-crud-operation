//package com.jspider.hibernate_uni_directional_mapping_project.controller;
//
//import com.jspider.hibernate_uni_directional_mapping_project.dao.PersonPassportDao;
//import com.jspider.hibernate_uni_directional_mapping_project.dto.Passport;
//
//public class GetPersonPassportByPersonIdController {
//	public static void main(String[] args) {
//			
//			
//			PersonPassportDao person=new PersonPassportDao().getPersonAndPassportByPersonIdDao(332244);
//			
//			if(person!=null) {
//				
//				System.out.println(person);
//				
//				Passport passport=person.getPassport();
//				
//				if(passport!=null) {
//					System.out.println(passport);
//				}
//				
//			}
//		}
//
//}




package com.jspider.hibernate_uni_directional_mapping_project.controller;

import com.jspider.hibernate_uni_directional_mapping_project.dao.PersonPassportDao;
import com.jspider.hibernate_uni_directional_mapping_project.dto.Passport;
import com.jspider.hibernate_uni_directional_mapping_project.dto.Person;

public class GetPersonPassportByPersonIdController {

	public static void main(String[] args) {
		
		
		Person person=new PersonPassportDao().getPersonAndPassportByPersonIdDao(332244);
		
		if(person!=null) {
			
			System.out.println(person);
			
			Passport passport=person.getPassport();
			
			if(passport!=null) {
				System.out.println(passport);
			}
			
		}
	}
}


