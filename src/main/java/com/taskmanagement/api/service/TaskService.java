package com.taskmanagement.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taskmanagement.api.exception.TaskNotFoundException;
import com.taskmanagement.api.model.Task;
import com.taskmanagement.api.repository.TaskRepository;

@Service
public class TaskService {
	
	private final TaskRepository taskRepository;
	
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}

//    private final List<Task> tasks = new ArrayList<>();
//    private Long nextId = 4L;
//
//    public TaskService() {
//        tasks.add(new Task(1L, "Learn Spring", "test", false));
//        tasks.add(new Task(2L, "Learn SQL", "test", false));
//        tasks.add(new Task(3L, "Learn MySQL", "test", false));
//    }

    public List<Task> getTasks() {
        return taskRepository.findAll();
    }

    public Task createTask(Task task) {
//        task.setId(nextId);
//        nextId++;
//        tasks.add(task);
//        return task;
    	return taskRepository.save(task);
    }

    public Task getTaskById(Long id) {
    	return taskRepository.findById(id)
    			.orElseThrow(()-> new TaskNotFoundException("Task not found with ID: "+id));
    }
    
    public Task updateTask(Long id, Task updateTask) {
    	Task currentTask = getTaskById(id);
    	
		currentTask.setTitle(updateTask.getTitle());
		currentTask.setDescription(updateTask.getDescription());
		currentTask.setCompleted(updateTask.isCompleted());
    	
    	return taskRepository.save(currentTask);
    }
    
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }
    
    
}