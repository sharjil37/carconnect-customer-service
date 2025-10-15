package com.carconnect.customer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.carconnect.customer.model.CreateCustomerReq;
import com.carconnect.customer.repo.CustomerRepo;
import com.carconnect.customer.entity.Customer;

@Service
@Transactional
public class CustomerService {

    private final CustomerRepo customerRepository;
    private final RestTemplate restTemplate;
    private final String authServiceUrl;

    public CustomerService(CustomerRepo repo,
                           RestTemplate restTemplate,
                           @Value("${auth.service.url:http://localhost:8080/auth}") String authServiceUrl) {
        this.customerRepository = repo;
        this.restTemplate = restTemplate;
        this.authServiceUrl = authServiceUrl;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    public Customer createCustomer(CreateCustomerReq req) {
        // Verify user exists in Auth Service
    	AuthUserDto user = null;
    	  try {
    	        user = restTemplate.getForObject(
    	            authServiceUrl + "/getUser/" + req.getUsername(),
    	            AuthUserDto.class
    	        );
    	    } catch (HttpClientErrorException.NotFound e) {
    	        throw new RuntimeException("User not found: " + req.getUsername());
    	    } catch (RestClientException e) {
    	        throw new RuntimeException("Error connecting to Auth Service: " + e.getMessage());
    	    }

        if (user == null || user.getUserId() == null) {
            throw new RuntimeException("User not found in Auth Service: " + req.getUsername());
        }

        // Prevent duplicates
        if (customerRepository.findByAuthUserId(user.getUserId()).isPresent()) {
            throw new RuntimeException("Customer already exists for user: " + req.getUsername());
        }

        // Create new Customer
        Customer c = new Customer();
        c.setAuthUserId(user.getUserId());
        c.setFirstName(req.getFirstName());
        c.setLastName(req.getLastName());
        c.setContactNum(req.getContactNum());
        return customerRepository.save(c);
    }

    // Simple internal class to parse Auth Service response
    private static class AuthUserDto {
        private Long userId;
        private String username;
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
    }
}