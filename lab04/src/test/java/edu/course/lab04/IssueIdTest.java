package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import org.junit.jupiter.api.Test;

class IssueIdTest {

    @Test
    void equalIssueIdsHaveEqualHashCodes() {
        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("JAVA", 10);

        assertEquals(firstId, secondId);
        assertEquals(firstId.hashCode(), secondId.hashCode());
    }

    @Test
    void issueIdsWithDifferentNumbersAreNotEqual() {
        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("JAVA", 11);

        assertNotEquals(firstId, secondId);
    }

    @Test
    void issueIdsWithDifferentProjectsAreNotEqual() {
        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("WEB", 10);

        assertNotEquals(firstId, secondId);
    }

    @Test
    void issueIdIsNotEqualToNullOrObjectOfAnotherType() {
        IssueId issueId = new IssueId("JAVA", 10);

        assertFalse(issueId.equals(null));
        assertFalse(issueId.equals("not an issue id"));
    }

    @Test
    void differentIssueIdsCanHaveTheSameHashCode() {
        IssueId firstId = new IssueId("Aa", 1);
        IssueId secondId = new IssueId("BB", 1);

        assertNotEquals(firstId, secondId);
        assertEquals(firstId.hashCode(), secondId.hashCode());
    }
}