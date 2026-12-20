package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {

    private static List<ProjectTask> sample() {
        return new ArrayList<>(List.of(
                new ProjectTask("T1", "Backend",  TaskStatus.DONE,        8),
                new ProjectTask("T2", "backend",  TaskStatus.IN_PROGRESS, 5),
                new ProjectTask("T3", "Frontend", TaskStatus.DONE,        8),
                new ProjectTask("T4", "Frontend", TaskStatus.NEW,         3),
                new ProjectTask("T5", "DevOps",   TaskStatus.CANCELLED,   2)
        ));
    }

    @Test
    void byStatus_returnsEmptyForEmptyList() {
        assertTrue(DataAnalytics.byStatus(List.of(), TaskStatus.DONE).isEmpty());
    }

    @Test
    void byStatus_returnsOnlyMatching() {
        List<ProjectTask> result = DataAnalytics.byStatus(sample(), TaskStatus.DONE);
        assertEquals(List.of("T1", "T3"),
                result.stream().map(ProjectTask::getTitle).toList());
    }


    @Test
    void normalizedCategories_sortedAndDeduped() {
        assertEquals(List.of("backend", "devops", "frontend"),
                DataAnalytics.normalizedCategories(sample()));
    }

    @Test
    void normalizedCategories_emptyForEmpty() {
        assertTrue(DataAnalytics.normalizedCategories(List.of()).isEmpty());
    }



    @Test
    void countByCategory_multipleGroups() {
        Map<String, Long> counts = DataAnalytics.countByCategory(sample());
        assertEquals(2L, counts.get("backend"));
        assertEquals(2L, counts.get("frontend"));
        assertEquals(1L, counts.get("devops"));
        assertEquals(3, counts.size());
    }

    @Test
    void countByCategory_singleElement() {
        List<ProjectTask> one = List.of(new ProjectTask("X", "Cat", TaskStatus.NEW, 1));
        assertEquals(Map.of("cat", 1L), DataAnalytics.countByCategory(one));
    }


    @Test
    void maxEffort_present() {
        Optional<ProjectTask> max = DataAnalytics.maxEstHours(sample());
        assertTrue(max.isPresent());
        assertEquals(8, max.orElseThrow().getEstHours());
        assertEquals("T1", max.orElseThrow().getTitle());
    }

    @Test
    void maxEffort_emptyList_returnsEmptyOptional() {
        Optional<ProjectTask> max = DataAnalytics.maxEstHours(List.of());
        assertTrue(max.isEmpty());
    }

    @Test
    void sortedByCategoryThenEffortDesc_equalPrimaryKeys() {
        List<ProjectTask> sorted = DataAnalytics.sortedByCategoryThenEstHoursDesc(sample());
        assertEquals(List.of("T1", "T2", "T5", "T3", "T4"),
                sorted.stream().map(ProjectTask::getTitle).toList());
    }


    @Test
    void inputListIsNotModified() {
        List<ProjectTask> source = sample();
        List<ProjectTask> snapshot = List.copyOf(source);

        DataAnalytics.byStatus(source, TaskStatus.DONE);
        DataAnalytics.normalizedCategories(source);
        DataAnalytics.countByCategory(source);
        DataAnalytics.maxEstHours(source);
        DataAnalytics.sortedByCategoryThenEstHoursDesc(source);

        assertEquals(snapshot, source);
    }

}
