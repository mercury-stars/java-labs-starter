package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class TaskAnalytics {

    private TaskAnalytics() { }
    
    public static Map<TaskStatus, Integer> countByStatus(List<ProjectTask> tasks) {
        Map<TaskStatus, Integer> result = new HashMap<>();
        for (ProjectTask t : tasks) {
            Integer prev = result.get(t.getStatus());
            result.put(t.getStatus(), prev == null ? 1 : prev + 1);
        }
        return result;
    }

    public static Set<String> uniqueCategories(List<ProjectTask> tasks) {
        Set<String> result = new HashSet<>();
        for (ProjectTask t : tasks) {
            result.add(t.getCategory());
        }
        return result;
    }

    public static List<ProjectTask> sortedByEstHoursThenId(List<ProjectTask> tasks) {
        List<ProjectTask> copy = new ArrayList<>(tasks);
        copy.sort(new Comparator<ProjectTask>() {
            @Override
            public int compare(ProjectTask a, ProjectTask b) {
                int byEffort = Integer.compare(a.getEstimatedHours(), b.getEstimatedHours());
                if (byEffort != 0) return byEffort;
                return Integer.compare(a.getId(), b.getId());
            }
        });
        return copy;
    }
    
}
