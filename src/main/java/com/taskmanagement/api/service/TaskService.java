package com.taskmanagement.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taskmanagement.api.exception.TaskNotFoundException;
import com.taskmanagement.api.model.Task;
import com.taskmanagement.api.repository.TaskRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskService {
	
	private final TaskRepository taskRepository;
	
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}
	
	@Transactional(readOnly = true)
	public List<Task> getTasks(Boolean completed) {

	    if (completed == null) {
	        return taskRepository.findAll();
	    }

	    return taskRepository.findByCompleted(completed);
	}

	@Transactional
	public Task createTask(Task task) {
	    return taskRepository.save(task);
	}

    @Transactional(readOnly = true)
    public Task getTaskById(Long id) {
    	return taskRepository.findById(id)
    			.orElseThrow(()-> new TaskNotFoundException("Task not found with ID: "+id));
    }
    
    @Transactional
    public Task updateTask(Long id, Task updateTask) {
    	Task currentTask = getTaskById(id);
    	
		currentTask.setTitle(updateTask.getTitle());
		currentTask.setDescription(updateTask.getDescription());
		currentTask.setCompleted(updateTask.isCompleted());
    	
    	return currentTask;
    }
    
    @Transactional
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }
    
    
}