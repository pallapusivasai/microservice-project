package com.example.taskservice;

import com.example.taskservice.model.Task;
import com.example.taskservice.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository repository;

    @Test
    void shouldSaveTask() {
        Task task = new Task();
        task.setTitle("Repo Test");
        task.setUserId(1L);

        repository.save(task);

        assertThat(repository.findAll()).hasSize(1);
    }
}
