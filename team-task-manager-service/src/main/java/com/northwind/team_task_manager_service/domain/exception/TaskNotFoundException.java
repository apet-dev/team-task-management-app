package com.northwind.team_task_manager_service.domain.exception;

import com.northwind.team_task_manager_service.domain.model.TaskId;

public class TaskNotFoundException extends DomainException {
    public TaskNotFoundException(TaskId taskId) {
        super("Task not found: " + taskId);
    }
}