package com.northwind.team_task_manager_service.domain.model;

import com.northwind.team_task_manager_service.domain.exception.InvalidTaskException;

import java.time.Instant;

/**
 * Task business domain model
 * and business behavior methods and validations
 */
public class Task {

    private static final int MAX_TITLE_LENGTH = 200;
    private static final int MAX_DESCRIPTION_LENGTH = 4000;
    private static final int MAX_PRIORITY_LENGTH = 20;
    private static final int MAX_STATUS_LENGTH = 20;

    private final TaskId id;
    private String title;
    private String description;
    private Priority priority;
    private Instant deadline;
    private Status status;
    private String assignee;
    private String createdBy;
    private final Instant createdAt;
    private Instant updatedAt;

    public Task(TaskId id, String title, String description, Priority priority, Instant deadline, Status status,
                String assignee, String createdBy, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.deadline = deadline;
        this.status = status;
        this.assignee = assignee;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    /**
     * Factory method for creating a brand-new Task.
     *
     */
    public static Task create(String title,
                              String description,
                              Priority priority,
                              Instant deadline,
                              Status status,
                              String assignee,
                              String createdBy) {
        validateTitle(title);
        validateDescription(description);
        validatePriority(priority);
        validateStatus(status);

        Instant now = Instant.now();
        return new Task(
                TaskId.generate(), title.trim(), description, priority, deadline,
                status, assignee, createdBy, now, now
        );
    }

    public static Task reconstitute(TaskId id, String title, String description, Priority priority, Instant deadline,
                                       Status status, String assignee, String createdBy,
                                       Instant createdAt, Instant updatedAt) {
        return new Task(id, title, description, priority, deadline, status, assignee, createdBy, createdAt, updatedAt);
    }

    // ---- Validation ----------------------------------------------------------

    private static void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new InvalidTaskException("Task title must not be blank");
        }
        if (title.trim().length() > MAX_TITLE_LENGTH) {
            throw new InvalidTaskException("Task title must not exceed " + MAX_TITLE_LENGTH + " characters");
        }
    }

    private static void validateDescription(String description) {
        if (description != null && description.length() > MAX_DESCRIPTION_LENGTH) {
            throw new InvalidTaskException("Task description must not exceed " + MAX_DESCRIPTION_LENGTH + " characters");
        }
    }

    private static void validatePriority(Priority priority) {
        if (priority != null && priority.name().length() > MAX_PRIORITY_LENGTH) {
            throw new InvalidTaskException("Task priority must not exceed " + MAX_PRIORITY_LENGTH + " characters");
        }
    }

    private static void validateStatus(Status status) {
        if (status != null && status.name().length() > MAX_STATUS_LENGTH) {
            throw new InvalidTaskException("Task status must not exceed " + MAX_STATUS_LENGTH + " characters");
        }
    }

    // ---- Business behavior -------------------------------------------------

    public void rename(String newTitle) {
        validateTitle(newTitle);
        this.title = newTitle.trim();
        touch();
    }

    public void updateDescription(String newDescription) {
        validateDescription(newDescription);
        this.description = newDescription;
        touch();
    }

    public void updatePriority(Priority newPriority) {
        validatePriority(newPriority);
        this.priority = newPriority;
        touch();
    }

    public void updateDeadline(Instant newDeadline) {
        this.deadline = newDeadline;
        touch();
    }

    public void updateStatus(Status newStatus) {
        validateStatus(newStatus);
        this.status = newStatus;
        touch();
    }

    public void updateAssignee(String newAssignee) {
        this.assignee = newAssignee;
        touch();
    }

    private void touch() {
        this.updatedAt = Instant.now();
    }

    public TaskId id() { return id; }
    public String title() { return title; }
    public String description() { return description; }
    public Priority priority() { return priority; }
    public Instant deadline() { return deadline; }
    public Status status() { return status; }
    public String assignee() { return assignee; }
    public String createdBy() { return createdBy; }
    public Instant createdAt() { return createdAt; }
    public Instant updatedAt() { return updatedAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task task)) return false;
        return id.equals(task.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

}
