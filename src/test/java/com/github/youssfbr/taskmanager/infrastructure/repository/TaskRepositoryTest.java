package com.github.youssfbr.taskmanager.infrastructure.repository;

import com.github.youssfbr.taskmanager.domain.ITaskRepositoryTest;

class TaskRepositoryTest extends ITaskRepositoryTest {

    @Override
    protected TaskRepository createRepository() {
        return new TaskRepository();
    }





}