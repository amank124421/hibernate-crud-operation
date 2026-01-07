package com.jspider.hibernate_uni_directional_many_to_many_mapping_project.dao;

import com.jspider.hibernate_uni_directional_many_to_many_mapping_project.dto.Students;
import java.util.Arrays;
import java.util.List;

import com.jspider.hibernate_uni_directional_many_to_many_mapping_project.dto.Subjects;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class StudentSubjectDao {
	
	EntityManager em = Persistence.createEntityManagerFactory("jpa").createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	public List<Students> saveStudentsDao(List<Students> students){
		
		try {
			if(students==null&&students.isEmpty()) {
				return null;
			}
			
			et.begin();
			for (Students students2 : students) {
				em.persist(students2);
			}
			et.commit();
			
			return students;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public List<Students> addStudentsWithSubjects(List<Students> students,List<String> subjectName){
		
		
		try {
			
			if(students.isEmpty()&&subjectName.isEmpty()) {
				return null;
			}
			
			et.begin();
			
			for (Students student : students) {
				
				for (String name : subjectName) {
					
					String selectSubjectQuery = "select s from Subjects s where s.name=?1";
					
					Query query=em.createQuery(selectSubjectQuery,Subjects.class);
					query.setParameter(1, name);
					
					Subjects subjects = (Subjects) query.getSingleResult();
					
					student.setSubjects(Arrays.asList(subjects));
					
					em.persist(student);
				}
				
			}
			
			et.commit();
			
			return students;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public Students getStudentsByIdDao(int studentId) {
		// TODO Auto-generated method stub
		return em.find(Students.class , studentId);
	}
}
