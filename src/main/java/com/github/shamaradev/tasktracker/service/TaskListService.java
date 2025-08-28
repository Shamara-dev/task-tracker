package com.github.shamaradev.tasktracker.service;

import com.github.shamaradev.tasktracker.model.entity.TaskList;

import java.util.List;
import java.util.Optional;

public interface TaskListService {

    List<TaskList> findAll();

    Optional<TaskList> findById(Long id);

    TaskList createTaskList(TaskList taskList);

    TaskList updateTaskList(Long id, TaskList taskList);

    void deleteTaskList(Long taskListId);
}
