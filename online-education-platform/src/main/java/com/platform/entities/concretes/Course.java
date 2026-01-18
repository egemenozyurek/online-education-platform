package com.platform.entities.concretes;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course {
	private int id;
	private String name;
	private BigDecimal price;
	private String description;
	
	private Instructor instructor;

	

}
