package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileLoader {
     
    private static final String EXPECTED_HEADER = "id;title;category;estimatedHours;status";
    private static final int EXPECTED_FIELDS = 5;

    public LoadResult load(Path path) {
        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException("не читается файл" + path, e);
        }

        List<Task> tasks = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        if (lines.isEmpty()) {
            errors.add(new ValidationError(1, "заголок", "нет заголовка"));
            return new LoadResult(tasks, errors);
        }

        String header = lines.get(0);
        if (!EXPECTED_HEADER.equals(header)) {
            errors.add(new ValidationError(1, "заголовок", "ожидаемый заголовок " + EXPECTED_HEADER ));
            return new LoadResult(tasks, errors);
        }

        for (int i = 1; i < lines.size(); i++) {
            int lineNumber = i + 1;
            String line = lines.get(i);
            if (line.isBlank()) {
                continue;
            }
            parseLine(line, lineNumber, tasks, errors);
        }

        return new LoadResult(tasks, errors);
    }

    private void parseLine(String line, int lineNumber, List<Task> tasks, List<ValidationError> errors) {
        String[] parts = line.split(";", -1);
        if (parts.length != EXPECTED_FIELDS) {
            errors.add(new ValidationError(lineNumber, "row", "expected " + EXPECTED_FIELDS + " fields, got " + parts.length));

            return;
        }

        String id = parts[0];
        String title = parts[1];
        String category = parts[2];
        String hoursStr = parts[3];
        String statusStr = parts[4];

        if (id.isBlank()) {
            errors.add(new ValidationError(lineNumber, "id", "empty"));
            return;
        }
        if  (title.isBlank()) {
            errors.add(new ValidationError(lineNumber, "title", "empty"));
            return;
        }
        if (category.isBlank()) {
            errors.add(new ValidationError(lineNumber, "category", "empty"));
            return;
        }

        int hours;
        try {
            hours = Integer.parseInt(hoursStr.trim());
        } catch (NumberFormatException e) {
            errors.add(new ValidationError(lineNumber, "estimatedHours", "не число: " + hoursStr));
            return;
        }
        if (hours < 0) {
            errors.add(new ValidationError(lineNumber, "estimatedHours", "должно быть >=0"));
            return;
        }

        TaskStatus status;
        try {
            status = TaskStatus.valueOf(statusStr.trim());
        } catch (IllegalArgumentException e) {
            errors.add(new ValidationError(lineNumber, "status", "неизвестный статус: " + statusStr));
            return;
        }

        tasks.add(new Task(id, title, category, hours, status));
    }
}
