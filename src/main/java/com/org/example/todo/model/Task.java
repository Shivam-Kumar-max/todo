package com.org.example.todo.model;

import jakarta.persistence.*;
@Entity
@Table(name = "tasks")
public class Task {
        @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String title;
    private String priority;
    private String status;

    public Task(){}

    public Task( String title, String priority, String status) {
        this.title = title;
        this.priority = priority;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
}