package com.github.youssfbr.taskmanager.infrastructure.repository;

import com.github.youssfbr.taskmanager.domain.ITaskRepository;
import com.github.youssfbr.taskmanager.domain.Task;
import com.github.youssfbr.taskmanager.domain.TaskId;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class TaskRepository implements ITaskRepository {
    private final Map<TaskId, Task> tasks = new HashMap<>();

    @Override
    public Task save(Task task) {
        tasks.put(task.getId(), task);
        return task;
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    @Override
    public Optional<Task> findById(TaskId id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public void delete(TaskId id) {
        tasks.remove(id);

    }
}
