package com.github.shamaradev.tasktracker.service.impl;

import com.github.shamaradev.tasktracker.model.entity.Task;
import com.github.shamaradev.tasktracker.model.entity.TaskList;
import com.github.shamaradev.tasktracker.model.entity.TaskStatus;
import com.github.shamaradev.tasktracker.repository.TaskListRepository;
import com.github.shamaradev.tasktracker.repository.TaskRepository;
import com.github.shamaradev.tasktracker.service.TaskService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    public TaskServiceImpl(TaskRepository taskRepository, TaskListRepository taskListRepository) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<Task> findAll(Long taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Override
    public Optional<Task> findById(Long taskListId, Long id) {
        return taskRepository.findByTaskListIdAndId(taskListId, id);
    }

    @Transactional
    @Override
    public Task createTask(Long taskListId, Task task) {
        if (task.getId() != null) {
            throw new IllegalArgumentException("Task already has an ID");
        }
        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task title is required");
        }
        if (task.getStatus() == null) {
            task.setStatus(TaskStatus.TODO);
        }

        TaskList taskList = taskListRepository.findById(taskListId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task list ID"));
        task.setTaskList(taskList);

        return taskRepository.save(task);
    }

    @Transactional
    @Override
    public Task updateTask(Long taskListId, Long id, Task task) {
        if (task.getId() == null) {
            throw new IllegalArgumentException("Task id is required");
        }
        if (!Objects.equals(id, task.getId())) {
            throw new IllegalArgumentException("Invalid task ID");
        }
        if (task.getStatus() == null) {
            throw new IllegalArgumentException("Task status is required");
        }

        Task existingTask = taskRepository.findByTaskListIdAndId(taskListId, id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());
        existingTask.setDueDate(task.getDueDate());

        return taskRepository.save(existingTask);
    }

    @Transactional
    @Override
    public void deleteTask(Long taskListId, Long taskId) {
        taskRepository.deleteByTaskListIdAndId(taskListId, taskId);
    }
}
