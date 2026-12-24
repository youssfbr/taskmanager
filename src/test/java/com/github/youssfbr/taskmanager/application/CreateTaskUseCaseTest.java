package com.github.youssfbr.taskmanager.application;

import com.github.youssfbr.taskmanager.application.input.CreateTaskInput;
import com.github.youssfbr.taskmanager.infrastructure.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CreateTaskUseCaseTest {
    CreateTaskUseCase useCase;

    @BeforeEach
    void setUp() {
        this.useCase = new CreateTaskUseCase(new TaskRepository());
    }

    @Test
    void shouldCreateTaskSuccessfully() {
        // given
        var input = new CreateTaskInput("Estudar Java", Optional.of("Finalizar o módulo de Records"));

        // when
        var output = useCase.execute(input);

        // then
        assertNotNull(output);
        assertNotNull(output.id());
        assertEquals("Estudar Java", output.title());
        assertEquals(Optional.of("Finalizar o módulo de Records"), output.description());
    }
}