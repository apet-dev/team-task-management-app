package com.northwind.team_task_manager_service.infrastructure.repository;


import com.northwind.team_task_manager_service.infrastructure.persistance.TaskJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;
import java.util.UUID;

public interface TaskJpaSpringDataRepository extends JpaRepository<TaskJpaEntity, UUID> {
    Optional<TaskJpaEntity> findByStatus(String status, int page, int size);
    Page<TaskJpaEntity> findByAssignee(String assignee, Pageable pageable);
}
