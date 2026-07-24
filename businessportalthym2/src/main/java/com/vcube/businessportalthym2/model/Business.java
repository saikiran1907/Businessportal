package com.vcube.businessportalthym2.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="business68")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Business {


	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Integer businessId;
	
	@Column(nullable=false)
	String BusinessName;
	
	@Column(nullable=false)
	String BusinessCategory;
	
	@Column(nullable=false)
	String BusinessType;
	
	@Column(unique=true,nullable=false)
	String Website;
	
	@Column(nullable=false)
	Integer YearEstablished;
	
}
