package com.omar.task.controller;

import com.omar.task.domain.CreateTaskRequest;
import com.omar.task.domain.UpdateTaskRequest;
import com.omar.task.domain.dto.CreateTaskRequestDto;
import com.omar.task.domain.dto.TaskDto;
import com.omar.task.domain.dto.UpdateTaskRequestDto;
import com.omar.task.domain.entity.Task;
import com.omar.task.mapper.TaskMapper;
import com.omar.task.services.TaskService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/v1/tasks")
public class TaskController {

  private final TaskService taskService;
  private final TaskMapper taskMapper;

  public TaskController(TaskService taskService, TaskMapper taskMapper) {
    this.taskService = taskService;
    this.taskMapper = taskMapper;
  }

  @PostMapping
  public ResponseEntity<TaskDto> createTask(
      @RequestBody @Valid CreateTaskRequestDto createTaskRequestDto) {
    CreateTaskRequest createTaskRequest = taskMapper.fromDto(createTaskRequestDto);
    Task task = taskService.createTask(createTaskRequest);
    TaskDto taskDto = taskMapper.toDto(task);

    return new ResponseEntity<>(taskDto, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<TaskDto>> listTasks() {
    List<Task> tasks = taskService.listTasks();
    List<TaskDto> taskDtos = tasks.stream().map(task -> taskMapper.toDto(task)).toList();
    return ResponseEntity.ok(taskDtos);
  }

  @PutMapping(path = "/{taskId}")
  public ResponseEntity<TaskDto> updateTask(
      @Valid @RequestBody UpdateTaskRequestDto updateTaskRequestDto, @PathVariable UUID taskId) {
    UpdateTaskRequest taskRequest = taskMapper.fromDto(updateTaskRequestDto);
    Task task = taskService.updateTask(taskId, taskRequest);
    TaskDto taskDto = taskMapper.toDto(task);

    return ResponseEntity.ok(taskDto);
  }

  @DeleteMapping(path = "/{taskId}")
  public ResponseEntity<Void> deleteTask(@PathVariable UUID taskId) {
    taskService.deleteTask(taskId);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
}
