package com.omar.task.domain.dto;

import com.omar.task.domain.entity.TaskPriority;
import com.omar.task.domain.entity.TaskStatus;
import java.time.LocalDate;
import java.util.UUID;

public record TaskDto(
    UUID id,
    String title,
    String description,
    LocalDate dueDate,
    TaskStatus status,
    TaskPriority priority) {}
