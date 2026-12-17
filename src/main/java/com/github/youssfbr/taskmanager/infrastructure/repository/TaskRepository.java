package com.github.youssfbr.taskmanager.infrastructure.repository;

import com.github.youssfbr.taskmanager.domain.ITaskRepository;
import com.github.youssfbr.taskmanager.domain.Task;
import com.github.youssfbr.taskmanager.domain.TaskId;

import java.util.List;
import java.util.Optional;

public class TaskRepository implements ITaskRepository {
    @Override
    public Task save(Task task) {
        return null;
    }

    @Override
    public List<Task> findAll() {
        return List.of();
    }

    @Override
    public Optional<Task> findById(TaskId id) {
        return Optional.empty();
    }

    @Override
    public void delete(TaskId task) {

    }
}
