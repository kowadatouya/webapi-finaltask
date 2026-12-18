package com.example.webapifinaltask.mapper;

import com.example.webapifinaltask.dto.Task;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TaskMapper {
    @Select("SELECT id, category, name, description, deadline, manager, status, completed, created_at FROM tasks ORDER BY created_at DESC")
    List<Task> getTaskList();

    @Select("SELECT id, category, name, description, deadline, manager, status, completed, created_at FROM tasks WHERE completed = #{completed} ORDER BY created_at DESC")
    List<Task> completedTaskList();

    @Insert("INSERT INTO tasks (category, name, description, deadline, manager, status) VALUES (#{category}, #{name}, #{description}, #{deadline}, #{manager}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id,createdAt", keyColumn = "id,created_at")
    int insert(Task task);

    @Delete("DELETE FROM tasks WHERE id = #{id}")
    int delete(long id);

    @Update("UPDATE tasks SET category = #{category}, name = #{name}, description = #{description}, deadline = #{deadline},manager = #{manager}, status = #{status}, completed = #{completed}  WHERE id = #{id}")
    int update(Task task);
}
