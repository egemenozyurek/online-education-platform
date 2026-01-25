package com.platform;


import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.platfom.core.logging.DatabaseLogger;
import com.platfom.core.logging.FileLogger;
import com.platfom.core.logging.Logger;
import com.platform.business.concretes.StudentManager;
import com.platform.entities.concretes.Course;
import com.platform.entities.concretes.Instructor;
import com.platform.entities.concretes.Student;

@SpringBootApplication
public class OnlineEducationPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnlineEducationPlatformApplication.class, args);
		
		System.out.println("--- SİSTEM TESTİ BAŞLADI ---");

	    
	    Instructor instructor1 = new Instructor(UUID.randomUUID(), "Kyle", "Crane", "kyle@techland.com", "12345");

	    
	    Course javaCourse = new Course(1, "Java & React Kampı", BigDecimal.valueOf(100), "Sıfırdan İleri Seviye", instructor1);

	    
	    Student student1 = new Student(UUID.randomUUID(), "Aiden", "Caldwell", "aiden@techland.com", "pass123");
	    
	    
	    student1.getEnrolledCourses().add(javaCourse);

	    System.out.println("Öğrenci: " + student1.getFirstName() + " " + student1.getLastName());
	    System.out.println("Aldığı Kurs: " + student1.getEnrolledCourses().get(0).getName());
	    System.out.println("Eğitmen: " + student1.getEnrolledCourses().get(0).getInstructor().getFirstName()); 
	    
	    List<Logger> loggers = List.of(new DatabaseLogger(), new FileLogger());
	    
	    StudentManager studentManager = new StudentManager(loggers);
	    
	    Student student2 = new Student(UUID.randomUUID(),"Waltz", "Kruger", "waltz@gre.com", "dunyaaygirorgutu");
	    studentManager.add(student2);
	}

}
