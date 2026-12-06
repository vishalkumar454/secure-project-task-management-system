package com.vishal.taskmanagement.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vishal.taskmanagement.dto.LoginRequest;
import com.vishal.taskmanagement.dto.LoginResponse;
import com.vishal.taskmanagement.dto.RegisterRequest;
import com.vishal.taskmanagement.dto.RegisterResponse;
import com.vishal.taskmanagement.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
	
	private final AuthService authService;
	
	@PostMapping("/register")
	public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
		RegisterResponse registerUser = authService.registerUser(registerRequest);
		return new ResponseEntity<RegisterResponse>(registerUser,HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest){
		LoginResponse loginUser = authService.loginUser(loginRequest);
		
		return new ResponseEntity<LoginResponse>(loginUser,HttpStatus.CREATED);
	}
}
