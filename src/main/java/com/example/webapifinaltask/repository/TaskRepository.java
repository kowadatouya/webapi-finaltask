package com.example.webapifinaltask.repository;

import com.example.webapifinaltask.dto.Task;
import com.example.webapifinaltask.mapper.TaskMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskRepository {
    private final TaskMapper taskMapper;
    public TaskRepository(TaskMapper taskMapper) {this.taskMapper = taskMapper;}
    public List<Task> findAll() {return taskMapper.getTaskList();}
    public List<Task> completeAll() {return taskMapper.completedTaskList();}
    public int insertTask(Task task) {
        return taskMapper.insert(task);
    }

    public boolean delete(long id) {
        return taskMapper.delete(id) == 1;
    }
    public int update(Task task){return taskMapper.update(task);}
}
