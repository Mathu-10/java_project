package com.kanbanboard.java_project.service;

import com.kanbanboard.java_project.model.Task;
import com.kanbanboard.java_project.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // Get all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Get a task by ID
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    // Create or update a task
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    // Delete a task by ID
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    // Update task status (for moving between Kanban columns)
    public Task updateTaskStatus(Long id, Task.Status status) {
        Task task = taskRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Task not found with id " + id));
        task.setStatus(status);
        return taskRepository.save(task);
    }
}
