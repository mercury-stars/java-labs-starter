package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public final class DataAnalytics {

    private DataAnalytics() {}

    public static List<ProjectTask> byStatus(List<ProjectTask> tasks, TaskStatus status) {
        return tasks.stream() 
            .filter(t -> t.getStatus() == status)
            .toList();
    }

    public static List<String> normalizedCategories(List<ProjectTask> tasks) {
        return tasks.stream()
            .map(ProjectTask::getCategory)
            .filter(c -> c != null && !c.isBlank())
            .map(c -> c.trim(). toLowerCase())
            .distinct()
            .sorted()
            .toList();
    }

    public static Map<String, Long> countByCategory(List<ProjectTask> tasks) {
        return tasks.stream()
            .collect(Collectors.groupingBy(
                t -> t.getCategory().trim().toLowerCase(),
                Collectors.counting()));
    }    

    public static Optional <ProjectTask> maxEstHours(List<ProjectTask> tasks) {
        return tasks.stream()
            .max(Comparator.comparingInt(ProjectTask::getEstHours));
    }

    public static List<ProjectTask> sortedByCategoryThenEstHoursDesc(List<ProjectTask> tasks) {
        return tasks.stream()
            .sorted(Comparator.comparing(ProjectTask::getCategory,
                        Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER))
                .thenComparing(ProjectTask::getEstHours, Comparator.reverseOrder()))
            .toList();
    }
}
