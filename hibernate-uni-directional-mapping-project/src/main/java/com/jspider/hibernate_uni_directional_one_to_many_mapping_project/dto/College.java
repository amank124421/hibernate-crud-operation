package com.jspider.hibernate_uni_directional_one_to_many_mapping_project.dto;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import lombok.Data;

@Entity
@Data
@NamedQuery(query = "Select c From College c where c.name=?1",name = "fetchCollegeByName")
public class College {

	@Id
	private int id;
	private String name;
	@Transient
	private String email;
	private String address;
	private int collegrank;
	
	@OneToMany(cascade = CascadeType.PERSIST)
	@JoinTable(
			name="coll_dept",
			joinColumns = @JoinColumn(name="coll_id"),
			inverseJoinColumns = @JoinColumn(name="dept_id")
			)
	private List<Departments> departments;
}
