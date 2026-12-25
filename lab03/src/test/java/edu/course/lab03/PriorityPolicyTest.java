package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class PriorityPolicyTest {

    @Test
    void effortPolicyUsesEstimatedHours() {
        PriorityPolicy policy = new EffortPriorityPolicy();

        ProjectTask task = new ProjectTask(
                "TASK-1",
                "Large task",
                TaskStatus.TODO,
                20
        );

        assertEquals(20, policy.calculatePriority(task));
    }

    @Test
    void effortPolicyGivesHigherPriorityToLargerTask() {
        PriorityPolicy policy = new EffortPriorityPolicy();

        ProjectTask smallTask = new ProjectTask(
                "TASK-1",
                "Small task",
                TaskStatus.TODO,
                4
        );

        ProjectTask largeTask = new ProjectTask(
                "TASK-2",
                "Large task",
                TaskStatus.TODO,
                12
        );

        assertEquals(
                4,
                policy.calculatePriority(smallTask)
        );

        assertEquals(
                12,
                policy.calculatePriority(largeTask)
        );
    }

    @Test
    void statusPolicyAssignsPriorityToTodo() {
        PriorityPolicy policy = new StatusPriorityPolicy();

        ProjectTask task = new ProjectTask(
                "TASK-1",
                "New task",
                TaskStatus.TODO,
                5
        );

        assertEquals(1, policy.calculatePriority(task));
    }

    @Test
    void statusPolicyAssignsHigherPriorityToDone() {
        PriorityPolicy policy = new StatusPriorityPolicy();

        ProjectTask task = new ProjectTask(
                "TASK-1",
                "Completed task",
                TaskStatus.DONE,
                5
        );

        assertEquals(3, policy.calculatePriority(task));
    }
}