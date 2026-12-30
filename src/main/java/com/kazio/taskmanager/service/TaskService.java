
package com.kazio.taskmanager.service;

import com.kazio.taskmanager.model.Task;
import com.kazio.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    // Keep a reference to the repository.
    private final TaskRepository taskRepository;

    // Ask Spring to provide the TaskRepository.
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Retrieve all tasks from the database.
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Save a new task.
    public Task addTask(String title) {
        Task task = new Task(title);
        return taskRepository.save(task);
    }

    // Change a task's completion status.
    public void completeTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        task.setCompleted(true);

        taskRepository.save(task);
    }

    // Delete a task using its ID.
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
