package com.jspider.hibernate_uni_directional_many_to_one_mapping_project.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Company {
	
	@Id
	private int id;
	private String name;
	private String gst;
	private String address;
	private int noOfEmp;
	

}
