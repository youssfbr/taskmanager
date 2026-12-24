package com.github.youssfbr.taskmanager.application;

import com.github.youssfbr.taskmanager.application.input.CreateTaskInput;
import com.github.youssfbr.taskmanager.domain.Task;
import com.github.youssfbr.taskmanager.infrastructure.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateTaskUseCaseTest1 {

    @Mock
    TaskRepository repository;

    @InjectMocks
    CreateTaskUseCase useCase;

    /*@BeforeEach
    void setUp() {
        this.useCase = new CreateTaskUseCase(new TaskRepository());
    }*/

    @Test
    void shouldCreateTaskSuccessfully() {
        // given
        var input = new CreateTaskInput("Estudar Java", Optional.of("Finalizar o módulo de Records"));

        when(repository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // when
        var output = useCase.execute(input);

        // then
        assertNotNull(output);
        assertNotNull(output.id());
        assertEquals("Estudar Java", output.title());
        assertEquals(Optional.of("Finalizar o módulo de Records"), output.description());

        verify(repository, times(1)).save(any(Task.class));
    }
}