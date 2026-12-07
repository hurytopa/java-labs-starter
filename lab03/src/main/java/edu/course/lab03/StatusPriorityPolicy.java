package edu.course.lab03;

import java.util.Objects;

public class StatusPriorityPolicy implements PriorityPolicy {

    @Override
    public int calculatePriority(ProjectTask task) {
        Objects.requireNonNull(task);

        return switch (task.getStatus()) {
            case TODO -> 1;
            case IN_PROGRESS -> 2;
            case DONE -> 3;
        };
    }
}