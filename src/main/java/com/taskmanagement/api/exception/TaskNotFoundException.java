package com.taskmanagement.api.exception;

public class TaskNotFoundException extends RuntimeException{
	
	public TaskNotFoundException(String errorMessage) {
		super(errorMessage);
	}

}
