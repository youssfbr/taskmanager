package com.github.youssfbr.taskmanager.application;

import com.github.youssfbr.taskmanager.application.input.CreateTaskInput;
import com.github.youssfbr.taskmanager.application.output.TaskOutput;
import com.github.youssfbr.taskmanager.domain.Task;
import com.github.youssfbr.taskmanager.infrastructure.repository.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateTaskUseCase {

    private final TaskRepository repository;

    public CreateTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(CreateTaskInput input) {
        // Lógica para criar uma nova tarefa
        // System.out.println("Criando tarefa: " + input.title() + " - " + input.description());

        final Task task = new Task(input.title() , input.description());
        // Aqui você pode adicionar a lógica para salvar a tarefa em um repositório ou banco de dados, se necessário.
        final Task saved = repository.save(task);

        return TaskOutput.from(saved);
    }
}
