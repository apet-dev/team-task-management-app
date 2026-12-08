package com.northwind.team_task_manager_service.domain.model;

import java.util.Set;

/**
 * Represents Task Priority
 * LOW, MEDIUM, HIGH
 */
public enum Priority {
    LOW {
        @Override
        public Set<Priority> allowedTransitions() {
            return Set.of(MEDIUM, HIGH);
        }
    },
    MEDIUM {
        @Override
        public Set<Priority> allowedTransitions() {
            return Set.of(LOW, HIGH);
        }
    },
    HIGH {
        @Override
        public Set<Priority> allowedTransitions() {
            return Set.of(LOW, MEDIUM);
        }
    };

    public abstract Set<Priority> allowedTransitions();

    public boolean canTransitionTo(Priority target) {
        return allowedTransitions().contains(target);
    }
}
