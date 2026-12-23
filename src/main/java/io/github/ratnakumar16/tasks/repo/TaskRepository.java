package io.github.ratnakumar16.tasks.repo;

import io.github.ratnakumar16.tasks.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(Task.Status status);
}
