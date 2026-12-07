package com.example.demo.dto;

public class RegisterRequestDTO {

	private String userName;
	private String password;
	private String role;
	
	public RegisterRequestDTO(String userName, String password, String role) {
		super();
		this.userName = userName;
		this.password = password;
		this.role=role;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public RegisterRequestDTO() {
		
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
