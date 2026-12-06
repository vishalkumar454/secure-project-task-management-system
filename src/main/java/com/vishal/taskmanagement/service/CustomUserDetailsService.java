package com.vishal.taskmanagement.service;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.vishal.taskmanagement.entity.User;
import com.vishal.taskmanagement.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
	
	private final UserRepository userRepository;

	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		User user = userRepository.findUserByEmail(email);
		
		if(user == null) {
			throw new UsernameNotFoundException("Invalid email or password");
		}
		
		return org.springframework.security.core.userdetails
				.User.withUsername(user.getEmail())
				.password(user.getPassword())
				.roles(user.getRole().name())
				.disabled(!Boolean.TRUE.equals(user.getActive()))
				.build();
	}

}
