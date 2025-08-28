package com.github.shamaradev.tasktracker.mappers;

import com.github.shamaradev.tasktracker.model.dto.TaskDto;
import com.github.shamaradev.tasktracker.model.entity.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
