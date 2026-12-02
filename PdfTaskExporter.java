package model;

import external.ThirdPartyPdfWriter;
import java.io.File;
import java.io.IOException;
import java.util.List;

/** ADAPTER (Structural pattern): translates TaskExporter calls into ThirdPartyPdfWriter calls. */
public class PdfTaskExporter implements TaskExporter {
    private final ThirdPartyPdfWriter writer;     // composition (object adapter)

    public PdfTaskExporter(ThirdPartyPdfWriter writer) { this.writer = writer; }

    @Override
    public void export(List<Task> tasks, String filePath) throws IOException {
        writer.openDocument("Task report (" + tasks.size() + " tasks)");
        for (Task t : tasks) writer.writeLine(t.toString());
        writer.saveTo(new File(filePath));
    }
}
