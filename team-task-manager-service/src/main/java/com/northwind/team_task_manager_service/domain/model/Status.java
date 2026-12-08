package com.northwind.team_task_manager_service.domain.model;

import java.util.Set;

/**
 * Represents Task Status
 * TODO, IN_PROGRESS, DONE, BLOCKED
 */
public enum Status {
    TODO {
        @Override
        public Set<Status> allowedTransitions() {
            return Set.of(IN_PROGRESS, DONE, BLOCKED);
        }
    },
    IN_PROGRESS {
        @Override
        public Set<Status> allowedTransitions() {
            return Set.of(DONE, BLOCKED);
        }
    },
    BLOCKED {
        @Override
        public Set<Status> allowedTransitions() {
            return Set.of(IN_PROGRESS, DONE);
        }
    },
    DONE {
        @Override
        public Set<Status> allowedTransitions() {
            return Set.of();
        }
    };

    public abstract Set<Status> allowedTransitions();

    public boolean canTransitionTo(Status target) {
        return allowedTransitions().contains(target);
    }
}
