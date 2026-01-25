package com.platform.business.concretes;

import java.util.List;
import java.util.ArrayList;

import com.platfom.core.logging.Logger;
import com.platform.entities.concretes.Student;

public class StudentManager {
	
	private List<Logger> loggers;
	private List<Student> students = new ArrayList<>();
	
	
	public StudentManager(List<Logger> loggers) {
		super();
		this.loggers = loggers;
	}


	public void add(Student student) {
		if (!student.getEmail().contains("@")) {
			System.out.println("Error: invalid email address");
			return;
		}
		
		for (Student s : students) {
			if (s.getEmail().equalsIgnoreCase(student.getEmail())) {
				System.out.println("Error: This email adress is already registered");
				return;
			}
		}
		
		students.add(student);
		System.out.println("Student added successfully: " + student.getFirstName());
		
		for(Logger logger : loggers) {
			logger.log(student.getFirstName() + " has been logged in the system");
		}
	}
}
