package com.vcube.businessportalthym2.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.businessportalthym2.model.Business;

@Repository
public interface BusinessRepo extends JpaRepository<Business,Integer> {

}
