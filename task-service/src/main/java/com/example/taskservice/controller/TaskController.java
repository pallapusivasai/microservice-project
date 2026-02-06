package com.example.taskservice.controller;

import com.example.taskservice.client.UserClient;
import com.example.taskservice.client.UserResponse;
import com.example.taskservice.model.Task;
import com.example.taskservice.repository.TaskRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository repository;
    private final UserClient userClient;

    public TaskController(TaskRepository repository, UserClient userClient) {
        this.repository = repository;
        this.userClient = userClient;
    }

    // CREATE TASK
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        // validate user exists
        UserResponse user = userClient.getUserById(task.getUserId());
        return repository.save(task);
    }

    // GET ALL TASKS
    @GetMapping
    public List<Task> getAllTasks() {
        return repository.findAll();
    }
}
