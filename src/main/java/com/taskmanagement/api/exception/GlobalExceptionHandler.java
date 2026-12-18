package com.taskmanagement.api.exception;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.taskmanagement.api.dto.ErrorResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(TaskNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleTaskNotFound(
	        TaskNotFoundException ex) {

	    ErrorResponseDTO response = new ErrorResponseDTO(
	            HttpStatus.NOT_FOUND.value(),
	            ex.getMessage(),
	            Instant.now(),
	            Map.of()
	    );

	    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponseDTO> handleValidationExceptions(
	        MethodArgumentNotValidException ex) {

	    Map<String, String> errors = new HashMap<>();

	    for (FieldError error : ex.getBindingResult().getFieldErrors()) {
	        errors.put(error.getField(), error.getDefaultMessage());
	    }

	    ErrorResponseDTO response = new ErrorResponseDTO(
	            HttpStatus.BAD_REQUEST.value(),
	            "Request validation failed",
	            Instant.now(),
	            errors
	    );

	    return ResponseEntity.badRequest().body(response);
	}
}
