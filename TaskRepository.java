package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Creational pattern: SINGLETON  -> one single store of tasks for the whole model.
 * Behavioral pattern: OBSERVER   -> this class is the Subject that notifies observers.
 */
public final class TaskRepository {

    // Initialization-on-demand holder: lazy, thread-safe, no explicit synchronization.
    private static class Holder {
        private static final TaskRepository INSTANCE = new TaskRepository();
    }

    public static TaskRepository getInstance() { return Holder.INSTANCE; }

    private final List<Task> tasks = new ArrayList<>();
    private final List<TaskObserver> observers = new ArrayList<>();
    private int nextId = 1;

    private TaskRepository() { }          // private constructor: no "new" from outside

    // ---------------- Observer: subject side ----------------
    public void addObserver(TaskObserver o)    { if (!observers.contains(o)) observers.add(o); }
    public void removeObserver(TaskObserver o) { observers.remove(o); }

    private void notifyObservers(String message) {
        List<Task> snapshot = findAll();
        for (TaskObserver o : new ArrayList<>(observers)) {
            o.onTasksChanged(snapshot, message);
        }
    }

    // ---------------- Business logic ----------------
    public Task add(String title, Priority priority) {
        if (title == null || title.isBlank())
            throw new IllegalArgumentException("The title must not be empty.");
        Task t = new Task(nextId++, title.trim(), priority);
        tasks.add(t);
        notifyObservers("Task added: " + t.getTitle());
        return t.copy();
    }

    public void complete(int id) {
        Task t = find(id).orElseThrow(() -> new IllegalArgumentException("Unknown task id " + id));
        t.markDone();
        notifyObservers("Task completed: " + t.getTitle());
    }

    public void delete(int id) {
        Task t = find(id).orElseThrow(() -> new IllegalArgumentException("Unknown task id " + id));
        tasks.remove(t);
        notifyObservers("Task deleted: " + t.getTitle());
    }

    public List<Task> findAll() {
        List<Task> copy = new ArrayList<>();
        for (Task t : tasks) copy.add(t.copy());
        return copy;
    }

    private Optional<Task> find(int id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst();
    }

    /** Only for unit tests / demo reset. */
    public void clear() { tasks.clear(); nextId = 1; }
}
