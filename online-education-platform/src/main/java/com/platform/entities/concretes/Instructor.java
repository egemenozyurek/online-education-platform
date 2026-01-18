package com.platform.entities.concretes;


import java.util.UUID;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Instructor extends User {
	private String about;
	
	public Instructor(UUID id, String firstName, String lastName, String email, String password) {
		super(id, firstName, lastName, email, password);
	}
}
