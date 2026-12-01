package com.example.webapifinaltask.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Task {
    private int id;
    private String category;
    private String name;
    private String description;
    private LocalDateTime deadline;
    private String manager;
    private String status;
    private boolean completed;
    private LocalDateTime createdAt;
}
