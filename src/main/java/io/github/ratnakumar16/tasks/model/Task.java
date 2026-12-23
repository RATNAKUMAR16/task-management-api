package io.github.ratnakumar16.tasks.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;

@Entity
@Table(name = "tasks")
public class Task {
    public enum Status { TODO, IN_PROGRESS, DONE }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Column(nullable = false, length = 140)
    private String title;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Status status = Status.TODO;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    public Task() {}
    public Task(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Instant getCreatedAt() { return createdAt; }
}
