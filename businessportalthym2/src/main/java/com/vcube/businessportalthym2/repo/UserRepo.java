package com.vcube.businessportalthym2.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.businessportalthym2.model.User;

@Repository
public interface UserRepo extends JpaRepository<User,Integer>{

	public abstract Optional<User> findByEmail(String email);
	
	public abstract boolean existsByEmail(String email);
	
}
