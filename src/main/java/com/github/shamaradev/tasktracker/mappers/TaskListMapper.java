package com.github.shamaradev.tasktracker.mappers;

import com.github.shamaradev.tasktracker.model.dto.TaskListDto;
import com.github.shamaradev.tasktracker.model.entity.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
