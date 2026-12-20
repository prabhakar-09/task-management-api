package com.taskmanagement.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanagement.api.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{
	
	

}
