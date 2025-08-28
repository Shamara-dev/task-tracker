package com.github.shamaradev.tasktracker.service.impl;

import com.github.shamaradev.tasktracker.model.entity.TaskList;
import com.github.shamaradev.tasktracker.repository.TaskListRepository;
import com.github.shamaradev.tasktracker.service.TaskListService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepository;

    public TaskListServiceImpl(TaskListRepository taskListRepository) {
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<TaskList> findAll() {
        return taskListRepository.findAll();
    }

    @Override
    public Optional<TaskList> findById(Long id) {
        return taskListRepository.findById(id);
    }

    @Override
    public TaskList createTaskList(TaskList taskList) {
        if (taskList.getId() != null) {
            throw new IllegalArgumentException("Task list already has an ID");
        }
        if (taskList.getTitle() == null || taskList.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task list title is required");
        }

        return taskListRepository.save(taskList);
    }

    @Transactional
    @Override
    public TaskList updateTaskList(Long id, TaskList taskList) {
        if (taskList.getId() == null) {
            throw new IllegalArgumentException("Task list id is required");
        }
        if (!Objects.equals(id, taskList.getId())) {
            throw new IllegalArgumentException("Task list id does not match");
        }

        TaskList existingTaskList = taskListRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task list id does not exist"));

        existingTaskList.setTitle(taskList.getTitle());
        existingTaskList.setDescription(taskList.getDescription());
        return taskListRepository.save(existingTaskList);
    }

    @Override
    public void deleteTaskList(Long taskListId) {
        taskListRepository.deleteById(taskListId);
    }
}
