package com.org.example.todo.controller;

import com.org.example.todo.model.Task;
import com.org.example.todo.services.TodoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TodoController {

    private final TodoService todoService;


    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("tasks", todoService.getAllTasks());
        return "home";
    }

    @PostMapping("/add-task")
    public String addTask(@RequestParam String title,
                          @RequestParam String priority) {
        Task task = new Task(title, priority, "Pending");
        todoService.addTask(task);
        return "redirect:/";
    }

    @GetMapping("/update-status/{id}")
    public String updateStatus(@PathVariable long id){
        todoService.updateTask(id);
        return "redirect:/";
    }

    @GetMapping("/delete-task/{id}")
    public String deleteTask(@PathVariable long id) {
        todoService.deleteTask(id);
        return "redirect:/";
    }
}