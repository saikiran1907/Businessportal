package com.vcube.businessportalthym2.security;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.vcube.businessportalthym2.model.User;
import com.vcube.businessportalthym2.repo.UserRepo;

@Service
public class BusinessUserDetailsService implements UserDetailsService {

	@Autowired
	private UserRepo userRepo;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		User user = userRepo.findByEmail(email)
				.orElseThrow(()-> 
				new UsernameNotFoundException("User Not Found"));
		
		
		return new org.springframework.security.core.userdetails
				.User(user.getEmail(), user.getPassword(),
				Collections.singleton(new SimpleGrantedAuthority(user.getRole())));
	}
}

