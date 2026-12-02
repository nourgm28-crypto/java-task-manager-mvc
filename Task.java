package model;

/** Business entity: a task. Immutable except for its "done" flag. */
public class Task {
    private final int id;
    private final String title;
    private final Priority priority;
    private boolean done;

    public Task(int id, String title, Priority priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public Priority getPriority() { return priority; }
    public boolean isDone() { return done; }
    void markDone() { this.done = true; }

    /** Defensive copy so that observers can never modify the model state. */
    Task copy() {
        Task t = new Task(id, title, priority);
        t.done = done;
        return t;
    }

    @Override
    public String toString() {
        return String.format("#%d [%s] %-30s (%s)", id, done ? "x" : " ", title, priority);
    }
}
