package com.vcube.businessportalthym2.service;

import java.util.List;

import com.vcube.businessportalthym2.model.Business;

public interface BusinessService {

	public abstract List<Business>getAllBusiness();
	
	public abstract Business saveBusiness(Business business);
	
	public abstract Business getBusinessById(Integer id);
	
	public abstract Business updateBusiness(Business business,Integer id);
	
	public abstract void deleteBusiness(Integer id);
}
