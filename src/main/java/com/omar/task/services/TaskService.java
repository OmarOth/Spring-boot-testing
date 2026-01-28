package com.omar.task.services;

import com.omar.task.domain.CreateTaskRequest;
import com.omar.task.domain.UpdateTaskRequest;
import com.omar.task.domain.entity.Task;
import java.util.List;
import java.util.UUID;

public interface TaskService {

  Task createTask(CreateTaskRequest request);

  List<Task> listTasks();

  Task updateTask(UUID taskId, UpdateTaskRequest request);

  void deleteTask(UUID taskId);
}
