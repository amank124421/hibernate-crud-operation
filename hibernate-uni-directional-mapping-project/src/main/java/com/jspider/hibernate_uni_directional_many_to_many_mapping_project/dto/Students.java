package com.jspider.hibernate_uni_directional_many_to_many_mapping_project.dto;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Entity
@Data
public class Students {
	
	@Id
	private int id;
	private String name;
	private String email;
	
	@ManyToMany(cascade =CascadeType.PERSIST)
	List<Subjects> subjects;
	

}
