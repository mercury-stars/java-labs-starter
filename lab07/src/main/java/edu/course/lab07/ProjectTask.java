package edu.course.lab07;

import java.util.Objects;

public final class ProjectTask {
    private final String title;
    private final String category;
    private final TaskStatus status;
    private final int estHours;

    public ProjectTask(String title, String category, TaskStatus status, int estHours) {
        this.title = Objects.requireNonNull(title, "title");
        this.category = Objects.requireNonNull(category, "category");
        this.status = Objects.requireNonNull(status, "status");
        if (estHours < 0) {
            throw new IllegalArgumentException("часы больше нуля");
        } this.estHours = estHours;
    }
    
    public String getTitle() {
        return title;
    }
    public String getCategory() {
        return category;
    }
    public TaskStatus getStatus() {
        return status;
    }
    public int getEstHours() {
        return estHours;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProjectTask t)) {
            return false;
        }
        return estHours == t.estHours && title.equals(t.title) && category.equals(t.category) && status == t.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, category, status, estHours);
    }

    @Override
    public String toString() {
        return "ProjectTask{" + title + ", " + category + ", " + status + ", " + estHours + "}";
    }
}
