package com.github.shamaradev.tasktracker.controller;

import com.github.shamaradev.tasktracker.mappers.TaskListMapper;
import com.github.shamaradev.tasktracker.model.dto.TaskListDto;
import com.github.shamaradev.tasktracker.model.entity.TaskList;
import com.github.shamaradev.tasktracker.service.TaskListService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/task-lists")
public class TaskListController {

    private final TaskListService taskListService;
    private final TaskListMapper taskListMapper;

    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
        this.taskListService = taskListService;
        this.taskListMapper = taskListMapper;
    }

    @GetMapping
    public List<TaskListDto> findAll() {
        return taskListService.findAll().stream()
                .map(taskListMapper::toDto)
                .toList();
    }

    @GetMapping("/{taskListId}")
    public Optional<TaskListDto> findById(@PathVariable Long taskListId) {
        return taskListService.findById(taskListId).map(taskListMapper::toDto);
    }

    @PostMapping
    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto) {
        TaskList createdTaskList = taskListService.createTaskList(taskListMapper.fromDto(taskListDto));
        return taskListMapper.toDto(createdTaskList);
    }

    @PutMapping("/{taskListId}")
    public TaskListDto updateTaskList(
            @PathVariable Long taskListId,
            @RequestBody TaskListDto taskListDto
    ) {
        TaskList updatedTaskList = taskListService.updateTaskList(taskListId, taskListMapper.fromDto(taskListDto));

        return taskListMapper.toDto(updatedTaskList);
    }

    @DeleteMapping("/{taskListId}")
    public void deleteTaskList(@PathVariable Long taskListId) {
        taskListService.deleteTaskList(taskListId);
    }
}
