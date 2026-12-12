package com.northwind.team_task_manager_service.infrastructure.repository;

import com.northwind.team_task_manager_service.domain.model.Task;
import com.northwind.team_task_manager_service.domain.model.TaskId;
import com.northwind.team_task_manager_service.domain.repository.TaskRepository;
import com.northwind.team_task_manager_service.infrastructure.mapper.TaskPersistenceMapper;
import com.northwind.team_task_manager_service.infrastructure.persistance.TaskJpaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TaskRepositoryAdapter implements TaskRepository {

    private final TaskJpaSpringDataRepository jpaRepository;
    private final TaskPersistenceMapper mapper;

    public TaskRepositoryAdapter(TaskJpaSpringDataRepository jpaRepository, TaskPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Task> findAll(int page, int size) {
        Page<TaskJpaEntity> result = jpaRepository.findAll(
                PageRequest.of(page, size, Sort.by("createdAt").descending()));
        return result.map(mapper::toDomain).getContent();
    }

    @Override
    public Optional<Task> findById(TaskId taskId) {
        return jpaRepository.findById(taskId.value()).map(mapper::toDomain);
    }

    @Override
    public List<Task> findByAssignee(String assignee, int page, int size) {
        Page<TaskJpaEntity> result = jpaRepository.findByAssignee(assignee,
                PageRequest.of(page, size, Sort.by("createdAt").descending()));
        return result.map(mapper::toDomain).getContent();
    }

    @Override
    public Optional<Task> findByStatus(String status, int page, int size) {
        return jpaRepository.findByStatus(status, page, size).map(mapper::toDomain);
    }

    @Override
    public Task save(Task task) {
        TaskJpaEntity saved = jpaRepository.save(mapper.toEntity(task));
        return mapper.toDomain(saved);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }

    @Override
    public void deleteById(TaskId taskId) {
        jpaRepository.deleteById(taskId.value());
    }

}