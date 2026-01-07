package com.jspider.hibernate_uni_directional_many_to_many_mapping_project.dto;

import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Data
@Entity
public class Subjects {
	
	@Id
	private int id;
	private String name;
	private String author;
	
	@ManyToMany(mappedBy = "subject")
	private List<Students> students;
	
	@Override
	public String toString() {
		return "Subjects [id=" + id + ", name=" + name+ ", author=" + author;
	}
}
