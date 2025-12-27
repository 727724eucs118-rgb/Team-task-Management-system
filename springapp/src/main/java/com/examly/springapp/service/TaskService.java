package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Task;

public interface TaskService {
    Task getTaskById(Long id);
    Task addTask(Task task);
    List<Task> getAllTasks();
    Task updateTaskStatus(Long id, String status);
    void deleteTask(Long id);
    List<Task> getTasksByUser(Long userId);
    List<Task> getTasksByStatus(String status);
}
