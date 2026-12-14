package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class TaskAnalyticsTest {
    private List<ProjectTask> sample() {
        return Arrays.asList(
                new ProjectTask(3, "A", "cat1", "src1", TaskStatus.NEW, 5),
                new ProjectTask(1, "B", "cat2", "src1", TaskStatus.DONE, 2),
                new ProjectTask(2, "C", "cat1", "src2", TaskStatus.NEW, 2),
                new ProjectTask(4, "D", "cat3", "src2", TaskStatus.IN_PROGRESS, 8)
        );
    }

    @Test
    void countsByStatus() {
        Map<TaskStatus, Integer> counts = TaskAnalytics.countByStatus(sample());
        assertEquals(2, counts.get(TaskStatus.NEW));
        assertEquals(1, counts.get(TaskStatus.DONE));
        assertEquals(1, counts.get(TaskStatus.IN_PROGRESS));
    }

    @Test
    void uniqueCategories() {
        Set<String> cats = TaskAnalytics.uniqueCategories(sample());
        assertEquals(3, cats.size());
        assertTrue(cats.containsAll(Arrays.asList("cat1", "cat2", "cat3")));
    }

    @Test
    void sortsByEffortThenIdWithoutMutatingSource() {
        List<ProjectTask> source = sample();
        List<ProjectTask> sorted = TaskAnalytics.sortedByEstHoursThenId(source);
        assertEquals(1, sorted.get(0).getId());
        assertEquals(2, sorted.get(1).getId());
        assertEquals(3, sorted.get(2).getId());
        assertEquals(4, sorted.get(3).getId());
        assertEquals(3, source.get(0).getId());
        assertEquals(1, source.get(1).getId());
    }
}
    
