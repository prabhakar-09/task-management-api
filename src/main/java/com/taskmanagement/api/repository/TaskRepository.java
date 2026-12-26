package com.taskmanagement.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanagement.api.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{
	
	List<Task> findByCompleted(boolean completed);
	List<Task> findByTitleContainingIgnoreCase(String keyword);
	List<Task> findByCompletedAndTitleContainingIgnoreCase(
	        boolean completed, String keyword);
	
}
