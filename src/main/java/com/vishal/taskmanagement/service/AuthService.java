package com.vishal.taskmanagement.service;

import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vishal.taskmanagement.dto.RegisterRequest;
import com.vishal.taskmanagement.dto.RegisterResponse;
import com.vishal.taskmanagement.entity.Role;
import com.vishal.taskmanagement.entity.User;
import com.vishal.taskmanagement.exception.EmailAlreadyRegisteredException;
import com.vishal.taskmanagement.exception.MobileNumberAlreadyRegisteredException;
import com.vishal.taskmanagement.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final UserRepository userRepository;
	private final ModelMapper modelMapper;
	private final PasswordEncoder passwordEncoder;
	
	public RegisterResponse registerUser(RegisterRequest registerRequest) {
		
		if(userRepository.existsByEmail(registerRequest.getEmail())) {
			throw new EmailAlreadyRegisteredException("this email already registered");
		}
		if(userRepository.existsByMobileNumber(registerRequest.getMobileNumber())) {
			throw new MobileNumberAlreadyRegisteredException("this mobile number is already registered");
		}
		
		User user = modelMapper.map(registerRequest, User.class);
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		user.setRole(Role.EMPLOYEE);
		
		user.setActive(true);
		
		User savedUser = userRepository.save(user);
		
		RegisterResponse registerResponse = modelMapper.map(savedUser, RegisterResponse.class);
		
		registerResponse.setMessage("Registration successful");
		
		return registerResponse;
		
		
	}
}
