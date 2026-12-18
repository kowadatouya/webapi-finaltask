package com.example.webapifinaltask.controller;

import com.example.webapifinaltask.dto.Task;
import com.example.webapifinaltask.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;
    public TaskController(TaskService taskService) {this.taskService = taskService;}

    @GetMapping
    public ResponseEntity<List<Task>> getTasks() {
        List<Task> tasks = taskService.findAll();
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/complete")
    public ResponseEntity<List<Task>> completeTasks() {
        List<Task> tasks = taskService.completeAll();
        return ResponseEntity.ok(tasks);
    }

    @PostMapping("/create")
    public ResponseEntity<Task> createTask(@RequestBody Task task,
                                           UriComponentsBuilder uriBuilder) {
        Task createdTask = taskService.saveTask(task);
        URI location = uriBuilder.path("/api/s/{taskid}")
                .buildAndExpand(createdTask.getId()).toUri();
        return ResponseEntity.created(location).body(createdTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@RequestBody Task task){
        taskService.update(task);
        return ResponseEntity.noContent().build();
    }
}
