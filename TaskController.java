package controller;

import java.io.IOException;
import model.Priority;
import model.TaskExporter;
import model.TaskRepository;
import view.ConsoleView;

/** CONTROLLER: translates user input into model calls; never draws anything itself. */
public class TaskController {
    private final TaskRepository model = TaskRepository.getInstance();   // Singleton
    private final TaskExporter exporter;                                  // Adapter (via interface)
    private final ConsoleView view;

    public TaskController(ConsoleView view, TaskExporter exporter) {
        this.view = view;
        this.exporter = exporter;
        model.addObserver(view);                                          // Observer registration
    }

    public void run() {
        view.showTasks(model.findAll());
        while (true) {
            view.showMenu();
            String choice = view.ask("Choice:");
            try {
                switch (choice) {
                    case "1" -> model.add(view.ask("Title:"), parsePriority(view.ask("Priority (LOW/MEDIUM/HIGH):")));
                    case "2" -> model.complete(Integer.parseInt(view.ask("Task id:")));
                    case "3" -> model.delete(Integer.parseInt(view.ask("Task id:")));
                    case "4" -> exportPdf(view.ask("File name (e.g. tasks.pdf):"));
                    case "0" -> { view.showInfo("Bye."); return; }
                    default  -> view.showError("Unknown choice.");
                }
            } catch (NumberFormatException e) {
                view.showError("Please enter a number.");
            } catch (IllegalArgumentException | IOException e) {
                view.showError(e.getMessage());
            }
        }
    }

    private void exportPdf(String path) throws IOException {
        exporter.export(model.findAll(), path);
        view.showInfo("Exported to " + path);
    }

    private Priority parsePriority(String s) {
        try { return Priority.valueOf(s.toUpperCase()); }
        catch (IllegalArgumentException e) { return Priority.MEDIUM; }
    }
}
