package com.example.demo.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.validation.FieldError;


import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionalHandler {
	
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFoundException(CustomerNotFoundException exp,HttpServletRequest request){
		
		ErrorResponse response= new ErrorResponse();
		response.setStatus(HttpStatus.NOT_FOUND.value());
		response.setMessage(exp.getMessage());
		response.setTimestamp(LocalDateTime.now());
		response.setPath(request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		
	}

	
	//400 Validation error
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> NotValidFoundException(MethodArgumentNotValidException valid , HttpServletRequest request){
		
		Map<String, String> errors=new HashMap<>();
		
		List<FieldError> fieldError = valid.getBindingResult().getFieldErrors();
		
		for(FieldError error :fieldError) {
			
			String field=error.getField();
			String message=error.getDefaultMessage();
			
			errors.put(field, message);
		}
		
		ErrorResponse response=new ErrorResponse();
		
		response.setStatus(HttpStatus.BAD_REQUEST.value());
		response.setMessage("Validation Failed");
		response.setTimestamp(LocalDateTime.now());
		response.setPath(request.getRequestURI());
		response.setErrors(errors);
		
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		
	}
}
