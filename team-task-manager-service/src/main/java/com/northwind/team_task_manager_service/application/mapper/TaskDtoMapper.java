package com.northwind.team_task_manager_service.application.mapper;

import com.northwind.team_task_manager_service.application.dto.TaskDTO;
import com.northwind.team_task_manager_service.domain.model.Task;
import org.springframework.stereotype.Component;

@Component
public record TaskDtoMapper() {
    public TaskDTO toDto(Task task){
        return new TaskDTO(
                task.id().value(),
                task.title(),
                task.description(),
                task.priority(),
                task.deadline(),
                task.status(),
                task.assignee(),
                task.createdBy(),
                task.createdAt(),
                task.updatedAt()
        );
    }
}
