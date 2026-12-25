package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class IssueRegistryTest {

    @Test
    void valueCanBeFoundUsingAnotherEqualKey() {
        IssueRegistry registry = new IssueRegistry();

        IssueId storedId = new IssueId("JAVA", 10);
        IssueId equalId = new IssueId("JAVA", 10);

        ProjectTask task = new ProjectTask("Implement equals and hashCode");

        registry.put(storedId, task);

        assertEquals(task, registry.get(equalId));
    }

    @Test
    void puttingEqualKeyReplacesValueWithoutIncreasingSize() {
        IssueRegistry registry = new IssueRegistry();

        IssueId firstId = new IssueId("JAVA", 10);
        IssueId equalId = new IssueId("JAVA", 10);

        ProjectTask firstTask = new ProjectTask("First task");
        ProjectTask secondTask = new ProjectTask("Second task");

        registry.put(firstId, firstTask);
        registry.put(equalId, secondTask);

        assertEquals(secondTask, registry.get(firstId));
        assertEquals(1, registry.size());
    }

    @Test
    void differentKeysWithTheSameHashCodeStoreDifferentValues() {
        IssueRegistry registry = new IssueRegistry();

        IssueId firstId = new IssueId("Aa", 1);
        IssueId secondId = new IssueId("BB", 1);

        ProjectTask firstTask = new ProjectTask("First task");
        ProjectTask secondTask = new ProjectTask("Second task");

        assertFalse(firstId.equals(secondId));
        assertEquals(firstId.hashCode(), secondId.hashCode());

        registry.put(firstId, firstTask);
        registry.put(secondId, secondTask);

        assertEquals(firstTask, registry.get(firstId));
        assertEquals(secondTask, registry.get(secondId));
        assertEquals(2, registry.size());
    }

    @Test
    void registryCanCheckKeyPresence() {
        IssueRegistry registry = new IssueRegistry();

        IssueId issueId = new IssueId("JAVA", 10);
        ProjectTask task = new ProjectTask("Create registry");

        registry.put(issueId, task);

        assertTrue(registry.containsKey(new IssueId("JAVA", 10)));
        assertFalse(registry.containsKey(new IssueId("JAVA", 11)));
    }

    @Test
    void registryCanRemoveValue() {
        IssueRegistry registry = new IssueRegistry();

        IssueId issueId = new IssueId("JAVA", 10);
        ProjectTask task = new ProjectTask("Remove this task");

        registry.put(issueId, task);

        ProjectTask removedTask = registry.remove(new IssueId("JAVA", 10));

        assertEquals(task, removedTask);
        assertFalse(registry.containsKey(issueId));
        assertEquals(0, registry.size());
    }

    @Test
    void gettingMissingValueReturnsNull() {
        IssueRegistry registry = new IssueRegistry();

        assertNull(registry.get(new IssueId("JAVA", 999)));
    }

    @Test
    void removingMissingValueReturnsNull() {
        IssueRegistry registry = new IssueRegistry();

        assertNull(registry.remove(new IssueId("JAVA", 999)));
    }
}