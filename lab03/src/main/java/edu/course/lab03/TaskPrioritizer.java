package edu.course.lab03;

import java.util.Objects;

public class TaskPrioritizer {
    private final PriorityPolicy priorityPolicy;

    public TaskPrioritizer(PriorityPolicy priorityPolicy) {
        this.priorityPolicy = Objects.requireNonNull(priorityPolicy);
    }

    public ProjectTask chooseMoreImportant(
            ProjectTask first,
            ProjectTask second
    ) {
        Objects.requireNonNull(first);
        Objects.requireNonNull(second);

        int firstPriority = priorityPolicy.calculatePriority(first);
        int secondPriority = priorityPolicy.calculatePriority(second);

        if (firstPriority >= secondPriority) {
            return first;
        }

        return second;
    }
}