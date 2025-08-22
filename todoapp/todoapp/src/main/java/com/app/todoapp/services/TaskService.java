package com.app.todoapp.services;

import com.app.todoapp.models.Task;
import com.app.todoapp.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public void createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepository.save(task);
    }

    public void toggleTask(Long id) {
    System.out.println("Toggling task with id: " + id);
    Task task = taskRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid task ID"));
    task.setCompleted(!task.isCompleted());
    taskRepository.save(task);
}

    public void deleteTask(Long id) {
    System.out.println("Deleting task with id: " + id);
    taskRepository.deleteById(id);
}
}