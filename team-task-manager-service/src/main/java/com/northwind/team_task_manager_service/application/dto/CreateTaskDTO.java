package com.northwind.team_task_manager_service.application.dto;

import com.northwind.team_task_manager_service.domain.model.Priority;
import com.northwind.team_task_manager_service.domain.model.Status;

import java.time.Instant;

public record CreateTaskDTO(
        String title,
        String description,
        Priority priority,
        Instant deadline,
        Status status,
        String assignee,
        String createdBy
) {
}
