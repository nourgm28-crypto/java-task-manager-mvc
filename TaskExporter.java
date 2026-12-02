package model;

import java.io.IOException;
import java.util.List;

/** TARGET interface expected by the model/controller (Adapter pattern). */
public interface TaskExporter {
    void export(List<Task> tasks, String filePath) throws IOException;
}
