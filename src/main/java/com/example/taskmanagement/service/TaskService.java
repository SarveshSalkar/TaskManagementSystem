package com.example.taskmanagement.service;

import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> getAll() {
        return repo.findAll();
    }

    public Optional<Task> getById(Long id) {
        return repo.findById(id);
    }

    public Task create(Task task) {
        return repo.save(task);
    }

    public Optional<Task> update(Long id, Task updated) {
        return repo.findById(id).map(task -> {
            task.setTitle(updated.getTitle());
            task.setDescription(updated.getDescription());
            task.setStatus(updated.getStatus());
            task.setPriority(updated.getPriority());
            return repo.save(task);
        });
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
