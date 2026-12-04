package com.vishal.taskmanagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(EmailAlreadyRegisteredException.class)
	public ResponseEntity<String> handleEmailAlreadyRegisteredException(
			EmailAlreadyRegisteredException emailAlreadyRegisteredException) {
		
		return new ResponseEntity<String>(emailAlreadyRegisteredException.getMessage(),HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(MobileNumberAlreadyRegisteredException.class)
	public ResponseEntity<String> handleMobileNumberAlreadyRegisteredException(
			MobileNumberAlreadyRegisteredException mobileNumberAlreadyRegisteredException){
		
		return new ResponseEntity<String>(mobileNumberAlreadyRegisteredException.getMessage(),HttpStatus.CONFLICT);
	}
}
