package com.omar.task.domain;

import com.omar.task.domain.entity.TaskPriority;
import com.omar.task.domain.entity.TaskStatus;
import java.time.LocalDate;

public record UpdateTaskRequest(
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority,
        TaskStatus status
) {}
