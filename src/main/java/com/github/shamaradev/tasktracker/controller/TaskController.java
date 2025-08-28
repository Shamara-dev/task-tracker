package com.github.shamaradev.tasktracker.controller;

import com.github.shamaradev.tasktracker.mappers.TaskMapper;
import com.github.shamaradev.tasktracker.model.dto.TaskDto;
import com.github.shamaradev.tasktracker.model.entity.Task;
import com.github.shamaradev.tasktracker.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/task-lists/{taskListId}/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @GetMapping
    public List<TaskDto> findAllTasks(@PathVariable Long taskListId) {
        return taskService.findAll(taskListId).stream()
                .map(taskMapper::toDto)
                .toList();
    }

    @GetMapping("/{taskId}")
    public Optional<TaskDto> findTaskById(
            @PathVariable Long taskListId,
            @PathVariable Long taskId
    ) {
        return taskService.findById(taskListId, taskId).map(taskMapper::toDto);
    }

    @PostMapping
    public TaskDto createTask(
            @PathVariable Long taskListId,
            @RequestBody TaskDto taskDto
    ) {
        Task createdTask = taskService.createTask(taskListId, taskMapper.fromDto(taskDto));

        return taskMapper.toDto(createdTask);
    }

    @PutMapping("/{taskId}")
    public TaskDto updateTask(
            @PathVariable Long taskListId,
            @PathVariable Long taskId,
            @RequestBody TaskDto taskDto
    ) {
        Task updatedTask = taskService.updateTask(taskListId, taskId, taskMapper.fromDto(taskDto));

        return taskMapper.toDto(updatedTask);
    }

    @DeleteMapping("/{taskId}")
    public void deleteTask(
            @PathVariable Long taskListId,
            @PathVariable Long taskId
    ) {
        taskService.deleteTask(taskListId, taskId);
    }

}
