package com.northwind.team_task_manager_service.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record CreateTaskRequest(
        @NotBlank @Size(max = 200) String title,
        @NotBlank @Size(max = 4000) String description,
        @NotNull String priority,
        @NotNull Instant deadline,
        @NotNull String assignee,
        @NotNull String createdBy
) {
}
