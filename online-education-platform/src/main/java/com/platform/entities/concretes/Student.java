package com.platform.entities.concretes;



import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data //for getters-setters
@NoArgsConstructor // empty constructors
@EqualsAndHashCode(callSuper = true)
public class Student extends User {
	private List<Course> enrolledCourses = new ArrayList<>();

	public Student(UUID id, String firstName, String lastName, String email, String password) {
		super (id, firstName, lastName, email, password);
	}
	
	
}
