package com.northwind.team_task_manager_service.controller.mapper;


import com.northwind.team_task_manager_service.application.dto.TaskDTO;
import com.northwind.team_task_manager_service.controller.dto.TaskResponse;
import org.springframework.stereotype.Component;

@Component
public class TaskWebMapper {
    public TaskResponse toResponse(TaskDTO dto) {
        return new TaskResponse(
                dto.id(), dto.title(), dto.description(), dto.priority(), dto.deadline(), dto.status(), dto.assignee(), dto.createdBy(), dto.createdAt(), dto.updatedAt()
        );
    }
}