package com.vcube.businessportalthym2.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.businessportalthym2.model.Business;
import com.vcube.businessportalthym2.repo.BusinessRepo;
import com.vcube.businessportalthym2.service.BusinessService;

@Service
public class BusinessServiceImpl implements BusinessService {

	@Autowired
	BusinessRepo businessRepo;

	@Override
	public List<Business> getAllBusiness() {
		return businessRepo.findAll();
	}

	@Override
	public Business saveBusiness(Business business) {
		return businessRepo.save(business);
	}

	@Override
	public Business getBusinessById(Integer id) {
		return businessRepo.findById(id).orElseThrow();
	}

	@Override
	public Business updateBusiness(Business business, Integer id) {

		Business dbBusiness = businessRepo.findById(id).orElseThrow(
				() -> new RuntimeException("Business Not Found"));

		dbBusiness.setBusinessName(business.getBusinessName());
		dbBusiness.setBusinessCategory(business.getBusinessCategory());
		dbBusiness.setBusinessType(business.getBusinessType());
		dbBusiness.setWebsite(business.getWebsite());
		dbBusiness.setYearEstablished(business.getYearEstablished());
		businessRepo.save(dbBusiness);
		return dbBusiness;
	}

	@Override
	public void deleteBusiness(Integer id) {
		businessRepo.deleteById(id);
	}

}
