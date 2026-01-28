package com.omar.task.services.impl;

import com.omar.task.domain.CreateTaskRequest;
import com.omar.task.domain.UpdateTaskRequest;
import com.omar.task.domain.entity.Task;
import com.omar.task.domain.entity.TaskStatus;
import com.omar.task.exception.TaskNotFoundException;
import com.omar.task.repository.TaskRepository;
import com.omar.task.services.TaskService;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class TaskServiceImpl implements TaskService {

  private final TaskRepository taskRepository;

  public TaskServiceImpl(TaskRepository taskRepository) {
    this.taskRepository = taskRepository;
  }

  @Override
  public Task createTask(CreateTaskRequest request) {
    Instant now = Instant.now();

    Task task =
        new Task(
            null,
            request.title(),
            request.description(),
            request.dueDate(),
            TaskStatus.OPEN,
            request.priority(),
            now,
            now);

    return taskRepository.save(task);
  }

  @Override
  public List<Task> listTasks() {
    return taskRepository.findAll(Sort.by(Sort.Direction.ASC, "created"));
  }

  @Override
  public Task updateTask(UUID taskId, UpdateTaskRequest request) {
    Task task =
        taskRepository.findById(taskId).orElseThrow(() -> new TaskNotFoundException(taskId));
    task.setTitle(request.title());
    task.setDescription(request.description());
    task.setDueDate(request.dueDate());
    task.setStatus(request.status());
    task.setPriority(request.priority());
    task.setUpdated(Instant.now());
    return taskRepository.save(task);
  }

  @Override
  public void deleteTask(UUID taskId) {
    taskRepository.deleteById(taskId);
  }
}
