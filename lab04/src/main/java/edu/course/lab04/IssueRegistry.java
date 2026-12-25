package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

public class IssueRegistry {
    private final Map<IssueId, ProjectTask> tasks;

    public IssueRegistry() {
        tasks = new HashMap<>();
    }

    public void put(IssueId issueId, ProjectTask task) {
        tasks.put(issueId, task);
    }

    public ProjectTask get(IssueId issueId) {
        return tasks.get(issueId);
    }

    public ProjectTask remove(IssueId issueId) {
        return tasks.remove(issueId);
    }

    public boolean containsKey(IssueId issueId) {
        return tasks.containsKey(issueId);
    }

    public int size() {
        return tasks.size();
    }
}