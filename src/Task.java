import java.util.ArrayList;
import java.util.List;

class Task {
    private String title;
    private boolean completed;
    private List<Task> subtasks = new ArrayList<>();

    public Task(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void toggleCompleted() {
        completed = !completed;
    }

    public List<Task> getSubtasks() {
        return subtasks;
    }

    public void addSubtask(Task task) {
        subtasks.add(task);
    }

    @Override
    public String toString() {
        return (completed ? "[x] " : "[ ] ") + title;
    }
}
