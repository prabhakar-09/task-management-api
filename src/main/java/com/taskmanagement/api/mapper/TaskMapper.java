package com.taskmanagement.api.mapper;

import com.taskmanagement.api.dto.TaskRequestDTO;
import com.taskmanagement.api.dto.TaskResponseDTO;
import com.taskmanagement.api.model.Task;

public class TaskMapper {
	
	public static Task toModel(TaskRequestDTO dto) {
		
		Task task = new Task();
		task.setTitle(dto.getTitle());
		task.setDescription(dto.getDescription());
		task.setCompleted(dto.isCompleted());
		
		return task;
		
	}
	
	public static TaskResponseDTO toResponseDTO(Task task) {
		
		TaskResponseDTO taskResponseDTO = new TaskResponseDTO();
		
		taskResponseDTO.setTitle(task.getTitle());
		taskResponseDTO.setDescription(task.getDescription());
		taskResponseDTO.setCompleted(task.isCompleted());
		taskResponseDTO.setId(task.getId());
		
		return taskResponseDTO;
	}

}
