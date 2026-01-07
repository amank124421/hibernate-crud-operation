package com.jspider.hibernate_uni_directional_mapping_project.dao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.jspider.hibernate_uni_directional_mapping_project.dto.Passport;
import com.jspider.hibernate_uni_directional_mapping_project.dto.Person;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class PersonPassportDao {

	EntityManager em = Persistence.createEntityManagerFactory("jpa").createEntityManager();
	EntityTransaction et = em.getTransaction();

	public Person savePersonPassportDao(Person person, Passport passport) {

		try {

			et.begin();

			//em.persist(passport);
			em.persist(person);

			et.commit();

			return person;

		} catch (Exception e) {

			e.printStackTrace();

			return null;
		}
	}

	public Person getPersonAndPassportByPersonIdDao(int personId) {

		return em.find(Person.class, personId);
	}

	public boolean deletePassportByPassportIdDao(int passportId) {

		Passport passport=em.find(Passport.class, passportId);
		
		if(passport!=null) {
			
			String nativeSelectQuery = "select * from person where passportid=?1";
			
			Query query=em.createNativeQuery(nativeSelectQuery,Person.class);
			
			query.setParameter(1, passportId);
			
			Person person=(Person) query.getSingleResult();
			
			et.begin();
			
			if(person!=null) {
				person.setPassport(null);
				em.merge(person);
			}
			em.remove(   passport);
			et.commit();
			return true;
		}
		
		return false;
	}
	
	public List<Person> fetchAllPersonWhichConnectedWithPassportDao() {
		return em.createQuery("from Person").getResultList();
	}
	
	public List<Object> getAllPersonAndPassportDao(){
		
		List<Passport> passports = em.createQuery("from Passport").getResultList();
		
		List<Person> persons = em.createQuery("from Person").getResultList();
		
		return new ArrayList<Object>(Arrays.asList(passports,persons));
	}
	
	public boolean deletePersonAndPassportByPersonIdDao(int personId) {

	   Person person=em.find(Person.class, personId);
	   
	   if(person!=null) {
			
			
			et.begin();
			em.remove(person);
			et.commit();
			return true;
		}
		
		return false;
	}

}