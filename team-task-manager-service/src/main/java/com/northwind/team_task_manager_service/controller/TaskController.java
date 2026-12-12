package com.northwind.team_task_manager_service.controller;

import com.northwind.team_task_manager_service.application.dto.CreateTaskDTO;
import com.northwind.team_task_manager_service.application.dto.TaskDTO;
import com.northwind.team_task_manager_service.application.dto.UpdateTaskDTO;
import com.northwind.team_task_manager_service.application.service.TaskApplicationService;
import com.northwind.team_task_manager_service.controller.dto.CreateTaskRequest;
import com.northwind.team_task_manager_service.controller.dto.TaskResponse;
import com.northwind.team_task_manager_service.controller.dto.UpdateTaskRequest;
import com.northwind.team_task_manager_service.controller.mapper.TaskWebMapper;
import com.northwind.team_task_manager_service.domain.model.Priority;
import com.northwind.team_task_manager_service.domain.model.Status;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "${crossorigin.url}")
@Controller
@RequestMapping(path = "${api.version}")
@Validated
@Tag(name = "Task", description = "Task catalog management")
public class TaskController {

    private final TaskApplicationService taskApplicationService;
    private final TaskWebMapper webMapper;

    public TaskController(TaskApplicationService taskApplicationService, TaskWebMapper webMapper) {
        this.taskApplicationService = taskApplicationService;
        this.webMapper = webMapper;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
                 produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Create a new task")
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest request) {
        TaskDTO created = taskApplicationService.createTask(new CreateTaskDTO(
                request.title(), request.description(), Priority.valueOf(request.priority()), request.deadline(),
                Status.valueOf("TODO"), request.assignee(), request.createdBy()
        ));
        return ResponseEntity.created(URI.create("/api/v1/tasks/" + created.id()))
                .body(webMapper.toResponse(created));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get task by id")
    public ResponseEntity<TaskResponse> getTask(@PathVariable UUID id) {
        return ResponseEntity.ok(webMapper.toResponse(taskApplicationService.getTask(id)));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "List tasks")
    public ResponseEntity<List<TaskResponse>> listTasks(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        List<TaskDTO> results = taskApplicationService.listTasks(page, size);
        return ResponseEntity.ok(results.stream().map(webMapper::toResponse).toList());
    }

    @GetMapping("/assignee/{name}")
    @Operation(summary = "List tasks by Assignee")
    public ResponseEntity<List<TaskResponse>> listTasksByAssignee(
            @PathVariable String name,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        List<TaskDTO> results = taskApplicationService.findByAssignee(name, page, size);
        return ResponseEntity.ok(results.stream().map(webMapper::toResponse).toList());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update task details")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable UUID id,
                                                   @Valid @RequestBody UpdateTaskRequest request) {
        TaskDTO updated = taskApplicationService.updateTask(
                new UpdateTaskDTO(id, request.title(), request.description(), Priority.valueOf(request.priority()),
                        request.deadline(), Status.valueOf(request.status()), request.assignee()));
        return ResponseEntity.ok(webMapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a task")
    public ResponseEntity<Void> deleteTask(@PathVariable UUID id) {
        taskApplicationService.deleteTask(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
