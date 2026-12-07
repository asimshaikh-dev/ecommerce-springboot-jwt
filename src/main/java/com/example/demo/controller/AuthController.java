package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.LoginResponseDTO;
import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.entity.UserEntity;
import com.example.demo.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	private final AuthService service;
	
	public AuthController(AuthService service) {
		this.service=service;
	}
	
	@PostMapping("/register")
	public ResponseEntity<UserEntity> register(@RequestBody RegisterRequestDTO request){
		
		UserEntity user= service.register(
				request.getUserName(),
				request.getPassword(),
				request.getRole());
		return ResponseEntity.status(HttpStatus.CREATED).body(user);
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequest){
	 String token=service.login(loginRequest);
		
		
		return ResponseEntity.ok( new LoginResponseDTO(token));
	}
}
