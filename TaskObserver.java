package model;

import java.util.List;

/**
 * Observer interface (Behavioral pattern: OBSERVER).
 * Declared in the MODEL so that the model never depends on the view.
 */
public interface TaskObserver {
    /** Called by the subject every time the list of tasks changes. */
    void onTasksChanged(List<Task> tasks, String message);
}
