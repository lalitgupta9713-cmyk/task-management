package com.lalit.task_management.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateTaskRequest {

    @NotBlank(message = "Title must not be blank")
    private String title;

    private String description;
}