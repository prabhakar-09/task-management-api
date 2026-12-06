package com.taskmanagement.api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.taskmanagement.api.model.Task;

@Service
public class TaskService {

    private final List<Task> tasks = new ArrayList<>();
    private Long nextId = 4L;

    public TaskService() {
        tasks.add(new Task(1L, "Learn Spring", "test", false));
        tasks.add(new Task(2L, "Learn SQL", "test", false));
        tasks.add(new Task(3L, "Learn MySQL", "test", false));
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public Task createTask(Task task) {
        task.setId(nextId);
        nextId++;
        tasks.add(task);
        return task;
    }

    public Task getTaskById(Long id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                return task;
            }
        }
        return null;
    }
}