package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CustomerRequestDTO;
import com.example.demo.dto.CustomerResponseDTO;
import com.example.demo.entity.CustomerEntity;
import com.example.demo.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class CustomerController {

	
	private final CustomerService service;
	
	public CustomerController(CustomerService service) {
		this.service=service;
	}
	
	@PostMapping("/customers")
	public ResponseEntity<CustomerResponseDTO> createCustomer(@Valid @RequestBody CustomerRequestDTO request) {
		 CustomerResponseDTO response=service.createCustomer(request);
		 
		 return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/customers") 
	public ResponseEntity<List<CustomerResponseDTO>> getCustomer() {
	     List<CustomerResponseDTO> response=service.getCustomer();
	    
	     return ResponseEntity.ok(response);
	
	}

	@GetMapping("customers/{id}")
	public ResponseEntity<CustomerResponseDTO> getCustomerById(@PathVariable String id) {
		 CustomerResponseDTO response=service.getCustomerById(id);
		 return ResponseEntity.ok(response);
	}
	
	
	@PutMapping("/customers/{id}")
	public ResponseEntity<CustomerResponseDTO> updateCustomer(@Valid @RequestBody CustomerRequestDTO request,@PathVariable String id) {
		 CustomerResponseDTO response=service.updateCustomer(request, id);
		 return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/customers/{id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable String id) {
		 service.deleteCustomer(id);
		 
		 return ResponseEntity.noContent().build();
	}
	
	
	
}
