package com.northwind.team_task_manager_service.application.service;

import com.northwind.team_task_manager_service.application.dto.CreateTaskDTO;
import com.northwind.team_task_manager_service.application.dto.TaskDTO;
import com.northwind.team_task_manager_service.application.dto.UpdateTaskDTO;

import java.util.List;
import java.util.UUID;

public interface TaskApplicationService {

   TaskDTO getTask(UUID id);
   List<TaskDTO> findByAssignee(String assignee, int page, int size));
   List<TaskDTO> listTasks(int page, int size);
   TaskDTO createTask(CreateTaskDTO createTaskDTO);
   TaskDTO updateTask(UpdateTaskDTO updateTaskDTO);
   void deleteTask(UUID id);

}
