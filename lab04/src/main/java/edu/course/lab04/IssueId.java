package edu.course.lab04;

import java.util.Objects;

public final class IssueId {
    private final String projectCode;
    private final int number;

    public IssueId(String projectCode, int number) {
        this.projectCode = Objects.requireNonNull(projectCode);
        this.number = number;
    }

    public String getProjectCode() {
        return projectCode;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (!(other instanceof IssueId)) {
            return false;
        }

        IssueId issueId = (IssueId) other;

        return number == issueId.number
                && projectCode.equals(issueId.projectCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectCode, number);
    }

    @Override
    public String toString() {
        return "IssueId{" +
                "projectCode='" + projectCode + '\'' +
                ", number=" + number +
                '}';
    }
}