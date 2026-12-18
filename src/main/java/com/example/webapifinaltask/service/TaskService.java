package com.example.webapifinaltask.service;

import com.example.webapifinaltask.dto.Task;
import com.example.webapifinaltask.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    public TaskService(TaskRepository taskRepository) {this.taskRepository = taskRepository;}

    public List<Task> findAll() {
        return taskRepository.findAll();
    }
    public List<Task> completeAll() {
        return taskRepository.completeAll();
    }
    public Task saveTask(Task task){
        taskRepository.insertTask(task);
        return task;
    }

    public boolean delete(long id) {
        if (!taskRepository.delete(id)) {
        }
        return true;
    }

    public Task update(Task task){
        taskRepository.update(task);
        return task;
    }
}
