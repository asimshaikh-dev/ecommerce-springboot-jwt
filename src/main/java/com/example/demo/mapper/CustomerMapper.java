package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.dto.CustomerRequestDTO;
import com.example.demo.dto.CustomerResponseDTO;
import com.example.demo.entity.CustomerEntity;

@Component
public class CustomerMapper {

	
	public CustomerEntity toEntity(CustomerRequestDTO request) {
		
		CustomerEntity entity= new CustomerEntity();
		
		entity.setName(request.getName());
		entity.setEmail(request.getEmail());
		entity.setPhone(request.getPhone());
		
		return entity;
	}
	
	public CustomerResponseDTO toResponse(CustomerEntity entity) {
		
		CustomerResponseDTO response=new CustomerResponseDTO();
		
		response.setId(entity.getId());
		response.setName(entity.getName());
		response.setEmail(entity.getEmail());
		response.setPhone(entity.getPhone());
		response.setCreatedAt(entity.getCreatedAt());
		response.setUpdatedAt(entity.getUpdatedAt());
		return response;
		
	}
}
