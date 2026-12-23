package com.github.youssfbr.taskmanager.domain;

import com.github.youssfbr.taskmanager.infrastructure.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public abstract class ITaskRepositoryTest {

    private TaskRepository repository;
    protected abstract TaskRepository createRepository();

    @BeforeEach
    void setUp() {
        this.repository = createRepository();
    }

    @Test
    void shouldSaveAndRetrieveTaskById() {
        // given
        var task = new Task("Passar na padaria", Optional.empty());

        // when
        var savedTask = repository.save(task);
        final Optional<Task> result = repository.findById(savedTask.getId());

        // then
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(savedTask.getId());
        assertThat(result.get().getTitle()).isEqualTo(task.getTitle());
        assertThat(result.get().getDescription()).isEqualTo(task.getDescription());
        assertThat(result.get().getStatus()).isEqualTo(task.getStatus());
    }

    @Test
    void shouldFindAllPersistedTasks() {
        // given
        var task1 = new Task("Arrumar chuveiro", Optional.of("Consertar o chuveiro que está vazando água"));
        var task2 = new Task("Trocar interruptor", Optional.of("Substituir o interruptor que não está funcionando"));

        repository.save(task1);
        repository.save(task2);

        // when
        final var allTasks = repository.findAll();

        // then
        assertThat(allTasks).hasSize(2);
        assertThat(allTasks).extracting(Task::getId).containsExactlyInAnyOrder(task1.getId(), task2.getId());
    }

    @Test
    void shouldDeleteTasksById() {
        // given
        var task = repository.save(new Task("Treinar na academia", Optional.empty()));
        var taskId = task.getId();

        // when
        repository.delete(taskId);
        final Optional<Task> result = repository.findById(taskId);

        // then
        assertThat(result).isEmpty();
    }

    @Test
    void shouldReturnEmptyWhenSearchingNonExistentTask() {
        // given
        var nonExistentTaskId = new TaskId();

        // when
        final Optional<Task> result = repository.findById(nonExistentTaskId);

        // then
        assertThat(result).isEmpty();
    }

    @Test
    void shouldUpdateTaskStatusSuccessfully() {
        // given
        var task = repository.save(new Task("Atualizar Carteira de Habilitação", Optional.empty()));

        task.setDescription(Optional.of("Não expirou ainda, mas vou atualizar antes do vencimento"));
        task.setStatus(TaskStatus.IN_PROGRESS);

        // when
        repository.save(task);
        final Optional<Task> updatedTask = repository.findById(task.getId());

        // then
        assertThat(updatedTask).isPresent();
        assertThat(updatedTask.get().getDescription()).isEqualTo(Optional.of("Não expirou ainda, mas vou atualizar antes do vencimento"));
        assertThat(updatedTask.get().getStatus()).isEqualTo(TaskStatus.IN_PROGRESS);
    }

}