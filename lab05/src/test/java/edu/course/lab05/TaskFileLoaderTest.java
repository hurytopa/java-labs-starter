package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TaskFileLoaderTest {
    private static final String HEADER =
            "id;title;category;estimatedHours;status";

    @TempDir
    Path tempDir;

    private final TaskFileLoader loader = new TaskFileLoader();

    @Test
    void loadsValidFileWithUnicodeText() throws IOException {
        Path file = writeFile(
                HEADER,
                "T-101;Подготовить релиз;backend;8;READY"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getTasks().size());
        assertEquals("Подготовить релиз", result.getTasks().get(0).getTitle());
        assertEquals(TaskStatus.READY, result.getTasks().get(0).getStatus());
        assertEquals(8, result.getTasks().get(0).getEstimatedHours());
        assertEquals(0, result.getErrors().size());
    }

    @Test
    void reportsEmptyField() throws IOException {
        Path file = writeFile(
                HEADER,
                "T-101;;backend;8;READY"
        );

        LoadResult result = loader.load(file);

        assertEquals(0, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("title", result.getErrors().get(0).getField());
        assertEquals(2, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void reportsInvalidNumber() throws IOException {
        Path file = writeFile(
                HEADER,
                "T-101;Prepare release;backend;many;READY"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("estimatedHours", result.getErrors().get(0).getField());
    }

    @Test
    void reportsUnknownStatus() throws IOException {
        Path file = writeFile(
                HEADER,
                "T-101;Prepare release;backend;8;UNKNOWN"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("status", result.getErrors().get(0).getField());
    }

    @Test
    void reportsWrongNumberOfColumns() throws IOException {
        Path file = writeFile(
                HEADER,
                "T-101;Prepare release;backend;8"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("row", result.getErrors().get(0).getField());
    }

    @Test
    void keepsValidRowsAndReportsInvalidRows() throws IOException {
        Path file = writeFile(
                HEADER,
                "T-101;Prepare release;backend;8;READY",
                "T-102;Fix tests;backend;bad;TODO",
                "T-103;Write docs;docs;2;DONE"
        );

        LoadResult result = loader.load(file);

        assertEquals(2, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("T-101", result.getTasks().get(0).getId());
        assertEquals("T-103", result.getTasks().get(1).getId());
        assertEquals(3, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void throwsDataLoadingExceptionForMissingFileAndKeepsCause() {
        Path missingFile = tempDir.resolve("missing.txt");

        DataLoadingException exception = assertThrows(
                DataLoadingException.class,
                () -> loader.load(missingFile)
        );

        assertNotNull(exception.getCause());
    }

    @Test
    void rejectsInvalidHeader() throws IOException {
        Path file = writeFile(
                "id;name;category;hours;status",
                "T-101;Prepare release;backend;8;READY"
        );

        assertThrows(IllegalArgumentException.class, () -> loader.load(file));
    }

    private Path writeFile(String... lines) throws IOException {
        Path file = tempDir.resolve("tasks.txt");
        Files.write(file, List.of(lines), StandardCharsets.UTF_8);
        return file;
    }
}