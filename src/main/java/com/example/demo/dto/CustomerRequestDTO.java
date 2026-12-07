package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CustomerRequestDTO {

	@NotBlank(message="Name is required")
	private String name;
	
	@NotBlank(message="email is required")
	@Email(message="Please provide valid email")
	private String email;
	
	@NotBlank(message="phone number is required")
	@Size(max=10,min=10,message="Phone must exactly contain 10 digits")
	private String phone;
	
	public void setName(String name) {
		this.name=name;
	}
	
	public String getName() {
		return name;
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

	public void setPhone(String phone) {
		this.phone = phone;
	}
}
