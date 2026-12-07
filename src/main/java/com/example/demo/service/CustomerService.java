package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CustomerRequestDTO;
import com.example.demo.dto.CustomerResponseDTO;
import com.example.demo.entity.CustomerEntity;
import com.example.demo.exception.CustomerNotFoundException;
import com.example.demo.mapper.CustomerMapper;
import com.example.demo.repository.CustomerRepository;

@Service
public class CustomerService {
	private static final Logger log= LoggerFactory.getLogger(CustomerService.class);
	
	private final CustomerRepository repository;
	private final CustomerMapper mapper;
	
	public CustomerService(CustomerRepository repository, CustomerMapper mapper) {
		this.repository=repository;
		this.mapper=mapper;
	}
	
	public CustomerResponseDTO createCustomer(CustomerRequestDTO request) {

		log.info("Starting Customer creation for email"+request.getEmail());
		LocalDateTime now = LocalDateTime.now();
		
		CustomerEntity entity=mapper.toEntity(request);
		
		entity.setCreatedAt(now);
		
		CustomerEntity savedEntity=repository.save(entity);
		log.debug("Customer details saved successfully in databse.");
		
		return mapper.toResponse(savedEntity);
	}
	
	public List<CustomerResponseDTO> getCustomer() {
		
		List<CustomerEntity> entities=repository.findAll();
		
		return entities.stream().map(mapper::toResponse).toList();
	}
	
	public CustomerResponseDTO getCustomerById(String id) {
		CustomerEntity entity= repository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Customer not found with id : "+ id));
		 log.warn("Customer not found with id : "+id);
		
		 return mapper.toResponse(entity);
	}
	
	public CustomerResponseDTO updateCustomer(CustomerRequestDTO request, String id) {
		CustomerEntity entity1=repository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Customer not found with id : "+ id));
		
		log.warn("Customer not found with id : "+id);
		
		//LocalDateTime now=LocalDateTime.now();
		//entity1.setId(entity.getId());
		entity1.setName(request.getName());
		entity1.setEmail(request.getEmail());
		entity1.setPhone(request.getPhone());
		entity1.setUpdatedAt(LocalDateTime.now());
		
		 CustomerEntity savedEntity=repository.save(entity1);
		 
		 log.debug("Customer details saved successfully in databse with id : "+id);
		 return mapper.toResponse(savedEntity);
	}
	
	
	public String deleteCustomer(String id) {
		CustomerEntity entity1= repository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Customer not found with id : "+ id));
				repository.delete(entity1);
				log.info("Customer details deleted successfully for id : "+id);
		return "Customer deleted succssfully!";
	}
}
