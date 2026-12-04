package com.vishal.taskmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vishal.taskmanagement.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findUserByEmail(String email);
	boolean existsByEmail(String email);
	boolean existsByMobileNumber(String mobileNumber);
	
}
