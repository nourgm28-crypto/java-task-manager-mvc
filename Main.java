package app;

import controller.TaskController;
import external.ThirdPartyPdfWriter;
import model.PdfTaskExporter;
import view.ConsoleView;

/** Composition root: wires view, adapter and controller together. */
public class Main {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        PdfTaskExporter exporter = new PdfTaskExporter(new ThirdPartyPdfWriter());
        new TaskController(view, exporter).run();
    }
}
