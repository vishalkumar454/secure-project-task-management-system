package com.vishal.taskmanagement.dto;

import com.vishal.taskmanagement.entity.Role;

@lombok.Data
public class LoginResponse {
	
	private Long id;
	
	private String name;
	
	private String email;
	
	private Role role;
	
	private String message;
}
