package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class ProjectTaskTest {

    @Test
    void taskStoresInitialValues() {
        ProjectTask task = new ProjectTask(
                "TASK-1",
                "Implement login",
                TaskStatus.TODO,
                8
        );

        assertEquals("TASK-1", task.getId());
        assertEquals("Implement login", task.getTitle());
        assertEquals(TaskStatus.TODO, task.getStatus());
        assertEquals(8, task.getEstimatedHours());
    }

    @Test
    void taskCanChangeStatus() {
        ProjectTask task = new ProjectTask(
                "TASK-1",
                "Implement login",
                TaskStatus.TODO,
                8
        );

        task.changeStatus(TaskStatus.DONE);

        assertEquals(TaskStatus.DONE, task.getStatus());
        assertTrue(task.isCompleted());
    }

    @Test
    void taskCanIncreaseEstimatedHours() {
        ProjectTask task = new ProjectTask(
                "TASK-1",
                "Implement login",
                TaskStatus.TODO,
                8
        );

        task.increaseEstimatedHours(4);

        assertEquals(12, task.getEstimatedHours());
    }

    @Test
    void taskRejectsNegativeEstimatedHours() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ProjectTask(
                        "TASK-1",
                        "Implement login",
                        TaskStatus.TODO,
                        -1
                )
        );
    }

    @Test
    void taskRejectsEmptyId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ProjectTask(
                        "",
                        "Implement login",
                        TaskStatus.TODO,
                        8
                )
        );
    }

    @Test
    void incompleteTaskIsNotCompleted() {
        ProjectTask task = new ProjectTask(
                "TASK-1",
                "Implement login",
                TaskStatus.IN_PROGRESS,
                8
        );

        assertFalse(task.isCompleted());
    }
}