package com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dao;

import java.util.List;

import com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dto.College;
import com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dto.Departments;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class CollegeDepartmentDao {
	
	EntityManager em = Persistence.createEntityManagerFactory("jpa").createEntityManager();
	EntityTransaction et = em.getTransaction();

	public College saveCollegeDepartmentDao(College college) {

		try {
			
			et.begin();
			
			em.persist(college);
			
			et.commit();
			
			return college;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public List<College> fetchCollegeByNameDao(String collegename) {
		
	   Query query=em.createNamedQuery("fetchCollegeByName");
	   
	   query.setParameter(1, collegename);
	   
	   return query.getResultList();
	}
	
	public boolean deleteDepartmentByDepartmentIdDao(int departmentId) {
		
		Departments departments = em.find(Departments.class, departmentId);
		
		if(departments!=null) {
			et.begin();
			
			Query query=em.createNamedQuery("deleteDeptById");
			query.setParameter(1, departments.getId());
			query.executeUpdate();
			
			em.remove(departments);
			et.commit();
			return true;
		}else {
			return false;
		}
	}

}
