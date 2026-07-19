package com.lalit.task_management.controller;


import com.lalit.task_management.dto.CreateTaskRequest;
import com.lalit.task_management.dto.UpdateTaskRequest;
import com.lalit.task_management.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.lalit.task_management.dto.TaskMapper;
import com.lalit.task_management.dto.TaskResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public TaskResponse createTask(@Valid @RequestBody CreateTaskRequest request) {
        return TaskMapper.toResponse(taskService.createTask(request.getTitle(), request.getDescription()));
    }

    @GetMapping
    public List<TaskResponse> getAllTasks() {
        return taskService.getAllTasks()
                .stream()
                .map(TaskMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public TaskResponse getTaskById(@PathVariable UUID id) {
        return TaskMapper.toResponse(taskService.getTaskById(id));
    }

    @PutMapping("/{id}")
    public TaskResponse updateTask(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateTaskRequest request) {

        return TaskMapper.toResponse(taskService.updateTask(
                id,
                request.getTitle(),
                request.getDescription(),
                request.getStatus()
        ));
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable UUID id) {
        taskService.deleteTask(id);
    }
}