package com.taskmanagement.api.dto;

import java.time.Instant;
import java.util.Map;

public class ErrorResponseDTO {
	
	private int status;
	private String message;
	private Instant timestamp;
	private Map<String, String> errors;
	public ErrorResponseDTO(int status, String message, Instant timestamp, Map<String, String> errors) {
		this.status = status;
		this.message = message;
		this.timestamp = timestamp;
		this.errors = errors;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Instant getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(Instant timestamp) {
		this.timestamp = timestamp;
	}
	public Map<String, String> getErrors() {
		return errors;
	}
	public void setErrors(Map<String, String> errors) {
		this.errors = errors;
	}
	@Override
	public String toString() {
		return "ErrorResponseDTO [status=" + status + ", message=" + message + ", timestamp=" + timestamp + ", errors="
				+ errors + "]";
	}
	
	

}
