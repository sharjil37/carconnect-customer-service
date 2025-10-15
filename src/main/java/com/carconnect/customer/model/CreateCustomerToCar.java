package com.carconnect.customer.model;

import java.util.List;


import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
public class CreateCustomerToCar {

	
	private String firstName;

	private String lastName;
	
	private String contactNum;
	
	private CreateCarReq cars;
		



}