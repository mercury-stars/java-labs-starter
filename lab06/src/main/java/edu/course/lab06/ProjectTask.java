package edu.course.lab06;

import java.util.Objects;

public class ProjectTask {

    private final int id;
    private final String title;
    private final String category;
    private final String source;
    private final TaskStatus status;
    private final int estimatedHours;
    
    public ProjectTask(int id, String title, String category, String source, TaskStatus status, int estimatedHours) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.source = source;
        this.status = status;
        this.estimatedHours = estimatedHours;
    }

     public int getId() { 
        return id; 
    }
    public String getTitle() { 
        return title; 
    }
    public String getCategory() { 
        return category; 
    }
    public String getSource() { 
        return source; 
    }
    public TaskStatus getStatus() { 
        return status; 
    }
    public int getEstimatedHours() { 
        return estimatedHours; 
    }

    @Override 
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProjectTask)) {
            return false;
        }
        ProjectTask that = (ProjectTask) obj;
        return id == that.id && estimatedHours == that.estimatedHours && Objects.equals(title, that.title) && Objects.equals(category, that.category) && Objects.equals(source, that.source) && status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, category, source, status, estimatedHours);
    }

    @Override
    public String toString() {
        return "ProjectTask{id=" + id + ", title='" + title + "', category='" + category
                + "', source='" + source + "', status=" + status + ", estimatedHours=" + estimatedHours + '}';
    }
}
