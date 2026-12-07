package com.example.demo.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.entity.UserEntity;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtService;

@Service
public class AuthService {

	private final UserRepository userrepo;
	private PasswordEncoder encoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	
	public AuthService(UserRepository userrepo, PasswordEncoder encoder, AuthenticationManager authenticationManager, JwtService jwtService) {
		this.userrepo=userrepo;
		this.encoder=encoder;
		this.authenticationManager=authenticationManager;
		this.jwtService=jwtService;
	}
	
	public UserEntity register(String userName, String password, String role) {
		
		UserEntity user=new UserEntity();
		
		user.setUserName(userName);
		user.setPassword(encoder.encode(password));
		user.setRole(role);
		return userrepo.save(user);
				
	}
	
	public String  login(LoginRequestDTO request) {
		
		Authentication authentication = authenticationManager.authenticate
				(new UsernamePasswordAuthenticationToken(request.getUserName(), request.getPassword()));
		
		return jwtService.generateToken(request.getUserName());
	}
	
}
