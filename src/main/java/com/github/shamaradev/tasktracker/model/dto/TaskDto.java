package com.github.shamaradev.tasktracker.model.dto;

import com.github.shamaradev.tasktracker.model.entity.TaskStatus;

import java.time.LocalDateTime;

public record TaskDto(
        Long id,
        String title,
        String description,
        TaskStatus status,
        LocalDateTime dueDate
) {
}
