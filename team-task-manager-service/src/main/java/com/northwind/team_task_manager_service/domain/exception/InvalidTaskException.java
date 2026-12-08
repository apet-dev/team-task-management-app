package com.northwind.team_task_manager_service.domain.exception;

public class InvalidTaskException extends DomainException {
    public InvalidTaskException(String message) {
        super(message);
    }
}
