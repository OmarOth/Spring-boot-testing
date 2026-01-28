package com.omar.task.mapper.impl;

import com.omar.task.domain.CreateTaskRequest;
import com.omar.task.domain.UpdateTaskRequest;
import com.omar.task.domain.dto.CreateTaskRequestDto;
import com.omar.task.domain.dto.TaskDto;
import com.omar.task.domain.dto.UpdateTaskRequestDto;
import com.omar.task.domain.entity.Task;
import com.omar.task.mapper.TaskMapper;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {
  @Override
  public CreateTaskRequest fromDto(CreateTaskRequestDto dto) {
    return new CreateTaskRequest(dto.title(), dto.description(), dto.dueDate(), dto.priority());
  }

  @Override
  public UpdateTaskRequest fromDto(UpdateTaskRequestDto dto) {
    return new UpdateTaskRequest(
        dto.title(), dto.description(), dto.dueDate(), dto.priority(), dto.status());
  }

  @Override
  public TaskDto toDto(Task task) {
    return new TaskDto(
        task.getId(),
        task.getTitle(),
        task.getDescription(),
        task.getDueDate(),
        task.getStatus(),
        task.getPriority());
  }
}
