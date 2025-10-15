package com.carconnect.customer.model;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
public class CreateCarReq {

		
	private String carName;

	private String carType;
	
	private String cost;

	private String carVariant;
	
	private String carCompany;
	
//	private String error;



}