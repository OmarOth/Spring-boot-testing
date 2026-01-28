package com.omar.task.mapper;

import com.omar.task.domain.CreateTaskRequest;
import com.omar.task.domain.UpdateTaskRequest;
import com.omar.task.domain.dto.CreateTaskRequestDto;
import com.omar.task.domain.dto.TaskDto;
import com.omar.task.domain.dto.UpdateTaskRequestDto;
import com.omar.task.domain.entity.Task;

public interface TaskMapper {
  CreateTaskRequest fromDto(CreateTaskRequestDto dto);

  UpdateTaskRequest fromDto(UpdateTaskRequestDto dto);

  TaskDto toDto(Task task);
}
