package com.jspider.hibernate_uni_directional_mapping_project.dto;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "person_passport")
public class Passport {

	@Id
	private int id;
	@Column(name = "person-address")
	private String address;
	private String type;
	
	
}
