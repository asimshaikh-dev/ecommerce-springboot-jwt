package com.example.demo.exception;

import java.time.LocalDateTime;
import java.util.Map;

public class ErrorResponse {

	private int status;
	private String message;
	private LocalDateTime timestamp;
	private String path;
	private Map<String,String> errors;
	
	public ErrorResponse() {
		
	}
	public ErrorResponse(int status, String message, LocalDateTime timestamp, String path, Map<String,String> errors) {
		super();
		this.status = status;
		this.message = message;
		this.timestamp = timestamp;
		this.path = path;
		this.errors=errors;
	}
	
	public void setStatus(int status) {
		this.status=status; 
	}
	
	public int getStatus() {
		return status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}
	public Map<String, String> getErrors() {
		return errors;
	}
	public void setErrors(Map<String, String> errors) {
		this.errors = errors;
	}

	
	
}
