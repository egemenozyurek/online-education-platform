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

	public void setPrice(BigDecimal price) {
		if(price.compareTo(BigDecimal.ZERO) < 0) {
			System.out.println("Error: course price cannot be negative ! price set to 0");
			this.price = BigDecimal.ZERO;
		} else {
			this.price = BigDecimal.ZERO;
		}
	}

	

}
