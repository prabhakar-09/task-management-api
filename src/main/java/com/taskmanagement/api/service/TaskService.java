package com.taskmanagement.api.service;

import org.springframework.stereotype.Service;

@Service
public class TaskService {
	
	public String getTask() {
		return "Task Management API is running";
	}

}
