package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.Test;

class TaskPrioritizerTest {

    @Test
    void prioritizerCanUseEffortPolicy() {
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

        TaskPrioritizer prioritizer =
                new TaskPrioritizer(new EffortPriorityPolicy());

        assertSame(
                largeTask,
                prioritizer.chooseMoreImportant(smallTask, largeTask)
        );
    }

    @Test
    void prioritizerCanUseStatusPolicy() {
        ProjectTask todoTask = new ProjectTask(
                "TASK-1",
                "New task",
                TaskStatus.TODO,
                100
        );

        ProjectTask doneTask = new ProjectTask(
                "TASK-2",
                "Completed task",
                TaskStatus.DONE,
                1
        );

        TaskPrioritizer prioritizer =
                new TaskPrioritizer(new StatusPriorityPolicy());

        assertSame(
                doneTask,
                prioritizer.chooseMoreImportant(todoTask, doneTask)
        );
    }

    @Test
    void changingPolicyChangesPrioritizerBehaviour() {
        ProjectTask firstTask = new ProjectTask(
                "TASK-1",
                "First task",
                TaskStatus.TODO,
                20
        );

        ProjectTask secondTask = new ProjectTask(
                "TASK-2",
                "Second task",
                TaskStatus.DONE,
                2
        );

        TaskPrioritizer prioritizer =
                new TaskPrioritizer(new EffortPriorityPolicy());

        assertSame(
                firstTask,
                prioritizer.chooseMoreImportant(firstTask, secondTask)
        );

        prioritizer = new TaskPrioritizer(
                new StatusPriorityPolicy()
        );

        assertSame(
                secondTask,
                prioritizer.chooseMoreImportant(firstTask, secondTask)
        );
    }
}