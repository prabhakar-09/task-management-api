package com.taskmanagement.api.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanagement.api.dto.TaskRequestDTO;
import com.taskmanagement.api.dto.TaskResponseDTO;
import com.taskmanagement.api.exception.TaskNotFoundException;
import com.taskmanagement.api.mapper.TaskMapper;
import com.taskmanagement.api.model.Task;
import com.taskmanagement.api.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	
	
	private final TaskService taskService;
	
	public TaskController(TaskService taskService) {
	    this.taskService = taskService;
	}

	@GetMapping
	public List<TaskResponseDTO> getTasks() {
		List<Task> tasks = taskService.getTasks();
		List<TaskResponseDTO> responseDTOs = new ArrayList<>();
		
		for (Task task : tasks) {
		    responseDTOs.add(TaskMapper.toResponseDTO(task));
		}
		
		return responseDTOs;
		
	}
	
	@PostMapping
	public ResponseEntity<TaskResponseDTO> createTask(@Valid @RequestBody TaskRequestDTO requestDTO) {

	    Task task = TaskMapper.toModel(requestDTO);

	    Task createdTask = taskService.createTask(task);
	    TaskResponseDTO responseDTO = TaskMapper.toResponseDTO(createdTask);

	    return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id) {
		Task task = taskService.getTaskById(id);
		
		if(task != null) {
			TaskResponseDTO taskResponseDTO = TaskMapper.toResponseDTO(task);
			return ResponseEntity.ok(taskResponseDTO);
		}
		throw new TaskNotFoundException("Task not with ID: "+id);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<TaskResponseDTO> updateTaskById(@Valid @PathVariable Long id, 
			@RequestBody TaskRequestDTO requestDTO){
		Task task = TaskMapper.toModel(requestDTO);
		
		Task taskResult = taskService.updateTask(id, task);
		
		TaskResponseDTO taskResponseDTO = TaskMapper.toResponseDTO(taskResult);
		
		return ResponseEntity.ok(taskResponseDTO);
			
		}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
	    boolean deleted = taskService.deleteTask(id);

	    if (deleted) {
	        return ResponseEntity.noContent().build();
	    }

	    return ResponseEntity.notFound().build();
	}
}
