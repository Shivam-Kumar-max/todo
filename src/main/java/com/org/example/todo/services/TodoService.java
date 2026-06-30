package com.org.example.todo.services;

import com.org.example.todo.model.Task;
import com.org.example.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TodoService {

    private final TaskRepository repository;

    public TodoService(TaskRepository repository){
        this.repository=repository;
    }

    public void addTask(Task task) {
        repository.save(task);
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }
    public void updateTask(long id){
    Task task = repository.findById(id).orElse(null);

    if (task != null){
        task.setStatus("Completed");
    }
    repository.save(task);
    }


    public void deleteTask(long id) {
        repository.deleteById(id);
            }
}