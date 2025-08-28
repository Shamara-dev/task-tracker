package com.github.shamaradev.tasktracker.mappers.impl;

import com.github.shamaradev.tasktracker.mappers.TaskListMapper;
import com.github.shamaradev.tasktracker.mappers.TaskMapper;
import com.github.shamaradev.tasktracker.model.dto.TaskListDto;
import com.github.shamaradev.tasktracker.model.entity.Task;
import com.github.shamaradev.tasktracker.model.entity.TaskList;
import com.github.shamaradev.tasktracker.model.entity.TaskStatus;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    public TaskListMapperImpl(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        if (taskListDto == null) {
            return null;
        }

        TaskList taskList = new TaskList();
        taskList.setTitle(taskListDto.title());
        taskList.setDescription(taskListDto.description());
        taskList.setTasks(Optional.ofNullable(taskListDto.tasks())
                .map(tasks -> tasks.stream()
                        .map(taskMapper::fromDto)
                        .toList()
                ).orElse(List.of()));

        return taskList;
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),
                Optional.ofNullable(taskList.getTasks())
                        .map(List::size)
                        .orElse(0),
                calculateTaskListProgress(taskList.getTasks()),
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper::toDto)
                                .toList()
                        ).orElse(List.of())
        );
    }

    private Double calculateTaskListProgress(List<Task> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return 0.0;
        }

        long doneTaskCount = tasks.stream()
                .filter(task -> TaskStatus.DONE == task.getStatus())
                .count();

        return (double) doneTaskCount / tasks.size();
    }
}
