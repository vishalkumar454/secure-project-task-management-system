package com.vishal.taskmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@lombok.Data
public class RegisterRequest {
	
	@NotBlank
	private String name;
	
	@Email
	@NotBlank
	private String email;
	
	@NotBlank
	@Size(min = 8,max = 20)
	private String password;
	
	@NotBlank
	@Pattern(regexp = "^[0-9]{10}$")
	private String mobileNumber;
	
	
}
