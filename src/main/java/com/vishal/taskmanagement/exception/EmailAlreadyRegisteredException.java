package com.vishal.taskmanagement.exception;

public class EmailAlreadyRegisteredException extends RuntimeException {
	
	
	public EmailAlreadyRegisteredException(String message) {
		super(message);
	}
}
