package com.northwind.team_task_manager_service.controller.dto;

import com.northwind.team_task_manager_service.domain.model.Priority;
import com.northwind.team_task_manager_service.domain.model.Status;

import java.time.Instant;
import java.util.UUID;

public record TaskResponse(
        UUID id,
        String title,
        String description,
        Priority priority,
        Instant deadline,
        Status status,
        String assignee,
        String createdBy,
        Instant createdAt,
        Instant updatedAt
) {
}
