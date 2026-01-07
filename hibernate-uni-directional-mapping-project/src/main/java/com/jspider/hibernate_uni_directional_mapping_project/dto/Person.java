package com.jspider.hibernate_uni_directional_mapping_project.dto;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Person {

	@Id
	private int id;
	private String name;
	private LocalDate dob;
	
	@CreationTimestamp
	private LocalDate registrationDate;

	@OneToOne(cascade = {CascadeType.PERSIST,CascadeType.REMOVE})
	@JoinColumn(name = "passportid")
	private Passport passport;
}
