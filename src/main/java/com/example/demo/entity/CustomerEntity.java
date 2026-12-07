package com.example.demo.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="Customer")
public class CustomerEntity {

	@Id
	private String id;
	private String name;
	private String email;
	private String phone;
	private LocalDateTime createdAt; 
	private LocalDateTime updatedAt;
	
	public void setId(String id) {
		this.id=id;
	}
	
	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime now) {
		this.updatedAt = now;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime now) {
		this.createdAt = now;
	}
	
	public CustomerEntity(String id, String name, String email, String phone, LocalDateTime createdAt,LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.name = name;		
		this.email = email;
		this.phone = phone;
		this.createdAt = createdAt;
		this.updatedAt=updatedAt;
	}
	public CustomerEntity() {
		
	}
}
