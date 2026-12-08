package com.northwind.team_task_manager_service.infrastructure.mapper;

import com.northwind.team_task_manager_service.domain.model.Priority;
import com.northwind.team_task_manager_service.domain.model.Status;
import com.northwind.team_task_manager_service.domain.model.Task;
import com.northwind.team_task_manager_service.domain.model.TaskId;
import com.northwind.team_task_manager_service.infrastructure.persistance.TaskJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskPersistenceMapper {

    public TaskJpaEntity toEntity(Task task) {
        return new TaskJpaEntity(
                task.id().value(),
                task.title(),
                task.description(),
                task.priority().name(),
                task.deadline(),
                task.status().name(),
                task.assignee(),
                task.createdBy(),
                task.createdAt(),
                task.updatedAt()
        );
    }

    public Task toDomain(TaskJpaEntity entity) {
        return Task.reconstitute(
                TaskId.of(entity.getId()),
                entity.getTitle(),
                entity.getDescription(),
                Priority.valueOf(entity.getPriority()),
                entity.getDeadline(),
                Status.valueOf(entity.getStatus()),
                entity.getAssignee(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}