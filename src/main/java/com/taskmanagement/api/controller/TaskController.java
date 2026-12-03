package com.taskmanagement.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanagement.api.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	
	
	private final TaskService taskService;
	
	public TaskController(TaskService taskService) {
	    this.taskService = taskService;
//	    System.out.println("TaskController bean created!");
	}

	@GetMapping
	public String getTasks() {
		return "Task Management API is running";
	}
}
