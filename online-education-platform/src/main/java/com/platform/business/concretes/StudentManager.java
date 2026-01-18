package com.platform.business.concretes;

import com.platform.entities.concretes.Student;

public class StudentManager {
	public void add(Student student) {
		System.out.println("Business layer has been worked: Student added to the system -> " + student.getFirstName());
	}
}
