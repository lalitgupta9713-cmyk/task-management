package com.lalit.task_management.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lalit.task_management.domain.model.Task;
import com.lalit.task_management.domain.model.TaskStatus;
import com.lalit.task_management.dto.CreateTaskRequest;
import com.lalit.task_management.dto.UpdateTaskRequest;
import com.lalit.task_management.exception.GlobalExceptionHandler;
import com.lalit.task_management.exception.TaskNotFoundException;
import com.lalit.task_management.service.TaskService;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaskController.class)
@Import(GlobalExceptionHandler.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private TaskService taskService;

    private Task createTask() {
        return Task.builder()
                .id(UUID.randomUUID())
                .title("Learn Spring Boot")
                .description("Complete assignment")
                .status(TaskStatus.TODO)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    void shouldCreateTask() throws Exception {

        Task task = createTask();

        when(taskService.createTask(any(), any()))
                .thenReturn(task);

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Learn Spring Boot");
        request.setDescription("Complete assignment");

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Learn Spring Boot"))
                .andExpect(jsonPath("$.description").value("Complete assignment"))
                .andExpect(jsonPath("$.status").value("TODO"));
    }

    @Test
    void shouldGetAllTasks() throws Exception {

        when(taskService.getAllTasks())
                .thenReturn(List.of(createTask()));

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Learn Spring Boot"));
    }

    @Test
    void shouldGetTaskById() throws Exception {

        Task task = createTask();

        when(taskService.getTaskById(task.getId()))
                .thenReturn(task);

        mockMvc.perform(get("/tasks/{id}", task.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Learn Spring Boot"));
    }

    @Test
    void shouldUpdateTask() throws Exception {

        Task task = createTask();

        task.setTitle("Updated Task");
        task.setDescription("Updated Description");
        task.setStatus(TaskStatus.COMPLETED);

        when(taskService.updateTask(
                eq(task.getId()),
                any(),
                any(),
                any()))
                .thenReturn(task);

        UpdateTaskRequest request = new UpdateTaskRequest();
        request.setTitle("Updated Task");
        request.setDescription("Updated Description");
        request.setStatus(TaskStatus.COMPLETED);

        mockMvc.perform(put("/tasks/{id}", task.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Task"))
                .andExpect(jsonPath("$.status").value("COMPLETED"));
    }

    @Test
    void shouldDeleteTask() throws Exception {

        UUID id = UUID.randomUUID();

        doNothing().when(taskService).deleteTask(id);

        mockMvc.perform(delete("/tasks/{id}", id))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturn400WhenTitleIsBlank() throws Exception {

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("");
        request.setDescription("Test");

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.title").value("Title must not be blank"));
    }

    @Test
    void shouldReturn404WhenTaskDoesNotExist() throws Exception {

        UUID id = UUID.randomUUID();

        when(taskService.getTaskById(id))
                .thenThrow(new TaskNotFoundException("Task not found"));

        mockMvc.perform(get("/tasks/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Task not found"));
    }
}