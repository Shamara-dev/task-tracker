package com.github.shamaradev.tasktracker.mappers.impl;

import com.github.shamaradev.tasktracker.mappers.TaskMapper;
import com.github.shamaradev.tasktracker.model.dto.TaskDto;
import com.github.shamaradev.tasktracker.model.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImp implements TaskMapper {

    @Override
    public Task fromDto(TaskDto taskDto) {
        if (taskDto == null) {
            return null;
        }

        Task task = new Task();
        task.setTitle(taskDto.title());
        task.setDescription(taskDto.description());
        task.setStatus(taskDto.status());
        task.setDueDate(taskDto.dueDate());

        return task;
    }

    @Override
    public TaskDto toDto(Task task) {
        if (task == null) {
            return null;
        }

        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getDueDate()
        );
    }
}
