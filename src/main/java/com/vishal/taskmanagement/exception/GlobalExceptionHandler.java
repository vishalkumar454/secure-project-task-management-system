package com.vishal.taskmanagement.exception;

import java.util.HashMap;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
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
	
	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<String> handleAuthenticationException(
			AuthenticationException authenticationException){
		return new ResponseEntity<String>("Invalid email or password",HttpStatus.UNAUTHORIZED);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(
			MethodArgumentNotValidException methodArgumentNotValidException){
		
		Map<String,String> errors  = new HashMap<>();
		
		methodArgumentNotValidException.getBindingResult().getFieldErrors().forEach(fieldError -> {
	        errors.put(fieldError.getField(), fieldError.getDefaultMessage());
	    });
		
		return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<String> handleHttpMessageNotReadableException(
			HttpMessageNotReadableException httpMessageNotReadableException){
		
		return new ResponseEntity<>("Request body is missing or invalid",HttpStatus.BAD_REQUEST);
	}
}
