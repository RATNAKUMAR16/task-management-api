package io.github.ratnakumar16.tasks.web;

import io.github.ratnakumar16.tasks.model.Task;
import io.github.ratnakumar16.tasks.repo.TaskRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private static final Logger log = LoggerFactory.getLogger(TaskController.class);
    private final TaskRepository repo;

    public record CreateTaskRequest(@NotBlank String title, String description) {}

    public TaskController(TaskRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Task> listAll(@RequestParam(required = false) Task.Status status) {
        return status == null ? repo.findAll() : repo.findByStatus(status);
    }

    @PostMapping
    public ResponseEntity<Task> create(@Valid @RequestBody CreateTaskRequest req) {
        Task saved = repo.save(new Task(req.title().trim(), req.description()));
        log.info("Created task id={}", saved.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateStatus(@PathVariable Long id, @RequestParam Task.Status status) {
        return repo.findById(id)
                .map(t -> { t.setStatus(status); return ResponseEntity.ok(repo.save(t)); })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
