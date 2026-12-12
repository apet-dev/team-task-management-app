package com.northwind.team_task_manager_service.domain.repository;

import com.northwind.team_task_manager_service.domain.model.Task;
import com.northwind.team_task_manager_service.domain.model.TaskId;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    List<Task> findAll(int page, int size);
    Optional<Task> findById(TaskId tasId);
    Optional<Task> findByAssignee(String name, int page, int size);
    Task save(Task task);
    Optional<Task> findByStatus(String status, int page, int size);
    long count();
    void deleteById(TaskId taskId);
}
