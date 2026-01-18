package com.platform.entities.concretes;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class User {
	private UUID id;
	private String firstName;
	private String lastName;
	private String email;
	private String password;
}
