package com.example.demo.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import jakarta.servlet.http.HttpServletRequest;

public class CustomerNotFoundException extends RuntimeException{
	
	public CustomerNotFoundException (String message) {
		super (message);
	}

}

//public ResponseEntity<ErrorResponse> HandlingCustomerNotFound(CustomerNotFoundException ex,HttpServletRequest request){
//	
//	ErrorResponse error=new ErrorResponse(
//			HttpStatus.NOT_FOUND.value(),
//			ex.getMessage(),
//			LocalDateTime.now(),
//			request.getRequestURI()
//			);
	