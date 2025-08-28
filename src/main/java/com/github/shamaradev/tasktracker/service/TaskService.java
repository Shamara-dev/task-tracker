package com.github.shamaradev.tasktracker.service;

import com.github.shamaradev.tasktracker.model.entity.Task;

import java.util.List;
import java.util.Optional;

public interface TaskService {

    List<Task> findAll(Long taskListId);

    Optional<Task> findById(Long taskListId, Long id);

    Task createTask(Long taskListId, Task task);

    Task updateTask(Long taskListId, Long id, Task task);

    void deleteTask(Long taskListId, Long taskId);
}
