package com.jspider.hibernate_uni_directional_many_to_one_mapping_project.dto;

import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;

public class Employees {
	
	@Id
	private int id;
	private String name;
	private String email;
	private long phone;
	
	@ManyToOne
	private Company company;
	

}
