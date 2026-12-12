package com.northwind.team_task_manager_service.infrastructure.repository;


import com.northwind.team_task_manager_service.infrastructure.persistance.TaskJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TaskJpaSpringDataRepository extends JpaRepository<TaskJpaEntity, UUID> {
    Optional<TaskJpaEntity> findByStatus(String status, int page, int size);
    Optional<TaskJpaEntity> findByAssignee(String assignee, int page, int size);
}
