package com.lalit.task_management.service;

import com.lalit.task_management.domain.repository.TaskRepository;
import com.lalit.task_management.exception.TaskNotFoundException;
import com.lalit.task_management.infrastructure.repository.InMemoryTaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.lalit.task_management.domain.model.Task;
import com.lalit.task_management.domain.model.TaskStatus;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        TaskRepository repository = new InMemoryTaskRepository();
        taskService = new TaskService(repository);
    }
    @Test
    void shouldCreateTask() {

        Task task = taskService.createTask(
                "Learn Spring Boot",
                "Complete the assignment"
        );

        assertNotNull(task);
        assertNotNull(task.getId());

        assertEquals("Learn Spring Boot", task.getTitle());
        assertEquals("Complete the assignment", task.getDescription());

        assertEquals(TaskStatus.TODO, task.getStatus());

        assertNotNull(task.getCreatedAt());
        assertNotNull(task.getUpdatedAt());
    }
    @Test
    void shouldGetTaskById() {

        Task createdTask = taskService.createTask(
                "Learn Spring Boot",
                "Complete the assignment"
        );

        Task fetchedTask = taskService.getTaskById(createdTask.getId());

        assertNotNull(fetchedTask);

        assertEquals(createdTask.getId(), fetchedTask.getId());
        assertEquals(createdTask.getTitle(), fetchedTask.getTitle());
        assertEquals(createdTask.getDescription(), fetchedTask.getDescription());
        assertEquals(createdTask.getStatus(), fetchedTask.getStatus());
        assertEquals(createdTask.getCreatedAt(), fetchedTask.getCreatedAt());
        assertEquals(createdTask.getUpdatedAt(), fetchedTask.getUpdatedAt());
    }

    @Test
    void shouldUpdateTask() {

        Task createdTask = taskService.createTask(
                "Learn Spring Boot",
                "Complete the assignment"
        );

        Task updatedTask = taskService.updateTask(
                createdTask.getId(),
                "Learn Spring Boot Updated",
                "Assignment completed",
                TaskStatus.COMPLETED
        );

        assertNotNull(updatedTask);

        assertEquals(createdTask.getId(), updatedTask.getId());
        assertEquals("Learn Spring Boot Updated", updatedTask.getTitle());
        assertEquals("Assignment completed", updatedTask.getDescription());
        assertEquals(TaskStatus.COMPLETED, updatedTask.getStatus());

        assertEquals(createdTask.getCreatedAt(), updatedTask.getCreatedAt());
        assertTrue(updatedTask.getUpdatedAt().isAfter(createdTask.getUpdatedAt())
                || updatedTask.getUpdatedAt().isEqual(createdTask.getUpdatedAt()));
    }

    @Test
    void shouldDeleteTask() {

        Task createdTask = taskService.createTask(
                "Learn Spring Boot",
                "Complete the assignment"
        );

        taskService.deleteTask(createdTask.getId());

        assertThrows(
                TaskNotFoundException.class,
                () -> taskService.getTaskById(createdTask.getId())
        );
    }

    @Test
    void shouldThrowExceptionWhenTaskDoesNotExist() {

        UUID id = UUID.randomUUID();

        assertThrows(
                TaskNotFoundException.class,
                () -> taskService.getTaskById(id)
        );
    }

}