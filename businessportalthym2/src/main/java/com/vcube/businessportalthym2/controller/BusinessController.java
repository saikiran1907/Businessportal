package com.vcube.businessportalthym2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.vcube.businessportalthym2.model.Business;
import com.vcube.businessportalthym2.service.BusinessService;

@Controller
@RequestMapping("/business")
public class BusinessController {

	@Autowired
	private BusinessService businessService;

	// Home Dashboard
	@GetMapping("/home")
	public String homePage() {
		return "dashboard";
	}

	// Display all business
	@GetMapping
	public String listBusiness(Model model) {
		model.addAttribute("business", businessService.getAllBusiness());
		return "list-business";
	}

	// Open Add Business Page
	@GetMapping("/add")
	public String addBusinessPage(Model model) {
		model.addAttribute("business", new Business());
		return "add-business";
	}

	// Save Business
	@PostMapping("/save")
	public String saveBusiness(@ModelAttribute Business business) {
		businessService.saveBusiness(business);
		return "redirect:/business";
	}

	// Open Edit Page
	@GetMapping("/edit/{id}")
	public String editBusiness(@PathVariable Integer id, Model model) {
		model.addAttribute("business", businessService.getBusinessById(id));
		return "update-business";
	}

	// Update business
	@PostMapping("/update")
	public String updateBusiness(@ModelAttribute Business business) {
		businessService.updateBusiness(business, business.getBusinessId());
		return "redirect:/business";
	}

	// Delete Business
	@GetMapping("/delete/{id}")
	public String deleteBusiness(@PathVariable Integer id) {
		businessService.deleteBusiness(id);
		return "redirect:/business";
	}

}
