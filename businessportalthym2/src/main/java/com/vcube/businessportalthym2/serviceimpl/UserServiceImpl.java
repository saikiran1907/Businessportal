package com.vcube.businessportalthym2.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.vcube.businessportalthym2.model.User;
import com.vcube.businessportalthym2.repo.UserRepo;
import com.vcube.businessportalthym2.service.UserService;

@Service
public class UserServiceImpl implements UserService{

	
	@Autowired
	UserRepo userRepo;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Override
	public User registerUser(User user) {
		
		if(userRepo.existsByEmail(user.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole("ROLE_USER");
		
		return userRepo.save(user);
	}

}
