package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileLoader {
    private static final String EXPECTED_HEADER =
            "id;title;category;estimatedHours;status";

    public LoadResult load(Path path) {
        List<String> lines;

        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException | SecurityException exception) {
            throw new DataLoadingException("Cannot read file: " + path, exception);
        }

        if (lines.isEmpty() || !EXPECTED_HEADER.equals(lines.get(0))) {
            throw new IllegalArgumentException("Invalid or missing file header");
        }

        List<ProjectTask> tasks = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        for (int index = 1; index < lines.size(); index++) {
            String line = lines.get(index);

            if (line.isBlank()) {
                continue;
            }

            parseLine(line, index + 1, tasks, errors);
        }

        return new LoadResult(tasks, errors);
    }

    private void parseLine(
            String line,
            int lineNumber,
            List<ProjectTask> tasks,
            List<ValidationError> errors
    ) {
        String[] fields = line.split(";", -1);

        if (fields.length != 5) {
            errors.add(new ValidationError(
                    lineNumber,
                    "row",
                    "Expected 5 fields but found " + fields.length
            ));
            return;
        }

        String id = fields[0].trim();
        String title = fields[1].trim();
        String category = fields[2].trim();
        String hoursText = fields[3].trim();
        String statusText = fields[4].trim();

        if (id.isEmpty()) {
            errors.add(new ValidationError(lineNumber, "id", "Id cannot be empty"));
            return;
        }
        if (title.isEmpty()) {
            errors.add(new ValidationError(lineNumber, "title", "Title cannot be empty"));
            return;
        }
        if (category.isEmpty()) {
            errors.add(new ValidationError(
                    lineNumber,
                    "category",
                    "Category cannot be empty"
            ));
            return;
        }
        if (hoursText.isEmpty()) {
            errors.add(new ValidationError(
                    lineNumber,
                    "estimatedHours",
                    "Estimated hours cannot be empty"
            ));
            return;
        }
        if (statusText.isEmpty()) {
            errors.add(new ValidationError(
                    lineNumber,
                    "status",
                    "Status cannot be empty"
            ));
            return;
        }

        int estimatedHours;
        try {
            estimatedHours = Integer.parseInt(hoursText);
        } catch (NumberFormatException exception) {
            errors.add(new ValidationError(
                    lineNumber,
                    "estimatedHours",
                    "Estimated hours must be an integer"
            ));
            return;
        }

        if (estimatedHours < 0) {
            errors.add(new ValidationError(
                    lineNumber,
                    "estimatedHours",
                    "Estimated hours cannot be negative"
            ));
            return;
        }

        TaskStatus status;
        try {
            status = TaskStatus.valueOf(statusText);
        } catch (IllegalArgumentException exception) {
            errors.add(new ValidationError(
                    lineNumber,
                    "status",
                    "Unknown status: " + statusText
            ));
            return;
        }

        tasks.add(new ProjectTask(id, title, category, estimatedHours, status));
    }
}