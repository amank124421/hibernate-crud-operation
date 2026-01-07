package com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dto;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import lombok.Data;

@Entity
@Data
@NamedNativeQuery(query = "delete from coll_dept where dept_id=?1",name = "deleteDeptById")
public class Departments {
	
	@Id
	private int id;
	private String name;
	private String hod;
		
}
