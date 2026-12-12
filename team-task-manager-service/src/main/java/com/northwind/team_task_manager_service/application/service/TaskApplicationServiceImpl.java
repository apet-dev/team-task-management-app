package com.northwind.team_task_manager_service.application.service;

import com.northwind.team_task_manager_service.application.dto.CreateTaskDTO;
import com.northwind.team_task_manager_service.application.dto.TaskDTO;
import com.northwind.team_task_manager_service.application.dto.UpdateTaskDTO;
import com.northwind.team_task_manager_service.application.mapper.TaskDtoMapper;
import com.northwind.team_task_manager_service.domain.exception.TaskNotFoundException;
import com.northwind.team_task_manager_service.domain.model.Task;
import com.northwind.team_task_manager_service.domain.model.TaskId;
import com.northwind.team_task_manager_service.domain.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class TaskApplicationServiceImpl implements TaskApplicationService {

    private final TaskRepository taskRepository;
    private final TaskDtoMapper taskDtoMapper;

    public TaskApplicationServiceImpl(TaskRepository taskRepository,
                                      TaskDtoMapper taskDtoMapper) {
        this.taskRepository = taskRepository;
        this.taskDtoMapper = taskDtoMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public TaskDTO getTask(UUID taskId) {
        return taskDtoMapper.toDto(loadTask(TaskId.of(taskId)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDTO> findByAssignee(String assignee, int page, int size) {
        return taskRepository.findByAssignee(assignee, page, size).stream().map(taskDtoMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDTO> listTasks(int page, int size) {
        return taskRepository.findAll(page, size).stream().map(taskDtoMapper::toDto).toList();
    }

    @Override
    @Transactional
    public TaskDTO createTask(CreateTaskDTO createTaskDTO) {
        Task task = Task.create(
                createTaskDTO.title(),
                createTaskDTO.description(),
                createTaskDTO.priority(),
                createTaskDTO.deadline(),
                createTaskDTO.status(),
                createTaskDTO.assignee(),
                createTaskDTO.createdBy()
                );
        return save(task);
    }

    @Override
    @Transactional
    public TaskDTO updateTask(UpdateTaskDTO updateTaskDTO) {
        Task task = loadTask(TaskId.of(updateTaskDTO.id()));
        task.rename(updateTaskDTO.title());
        task.updateDescription(updateTaskDTO.description());
        task.updatePriority(updateTaskDTO.priority());
        task.updateDeadline(updateTaskDTO.deadline());
        task.updateStatus(updateTaskDTO.status());
        task.updateAssignee(updateTaskDTO.assignee());
        return save(task);
    }

    @Override
    @Transactional
    public void deleteTask(UUID taskId) {
        TaskId id = TaskId.of(taskId);
        loadTask(id);
        taskRepository.deleteById(id);
    }

    // ---- helpers ------------------------------------------------------------

    private Task loadTask(TaskId id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    private TaskDTO save(Task task) {
        Task saved = taskRepository.save(task);
        return taskDtoMapper.toDto(saved);
    }

}
