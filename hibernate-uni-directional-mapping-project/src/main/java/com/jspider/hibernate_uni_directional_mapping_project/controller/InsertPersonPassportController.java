package com.jspider.hibernate_uni_directional_mapping_project.controller;

import java.time.LocalDate;

import com.jspider.hibernate_uni_directional_mapping_project.dao.PersonPassportDao;
import com.jspider.hibernate_uni_directional_mapping_project.dto.Passport;
import com.jspider.hibernate_uni_directional_mapping_project.dto.Person;

public class InsertPersonPassportController {

	public static void main(String[] args) {
		
//		Passport passport = new Passport();
//		passport.setId(54545);
//		passport.setAddress("Lucknow");
//		passport.setType("Z+");
//		
//		
//		Person person = new Person();
//		person .setId(88332);
//		person.setName("Siraj");
//		person.setDob(LocalDate.parse("1994-10-10"));
//		
//		person.setPassport(passport);
		
		PersonPassportDao dao = new PersonPassportDao();
		
//		dao.savePersonPassportDao(person, passport)

		dao.deletePersonAndPassportByPersonIdDao(5432);
	}
}

