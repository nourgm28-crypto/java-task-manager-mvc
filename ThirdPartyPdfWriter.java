package external;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

/**
 * ADAPTEE: simulates an external PDF library that we CANNOT modify.
 * Its interface (openDocument / writeLine / saveTo) does not match TaskExporter.
 * It produces a minimal but valid one-page PDF.
 */
public class ThirdPartyPdfWriter {
    private String title = "";
    private final List<String> lines = new ArrayList<>();

    public void openDocument(String title) { this.title = title; lines.clear(); }
    public void writeLine(String text)     { lines.add(text); }

    public void saveTo(File file) throws IOException {
        StringBuilder content = new StringBuilder("BT /F1 16 Tf 50 780 Td (" + esc(title) + ") Tj ET\n");
        int y = 750;
        for (String l : lines) {
            content.append("BT /F1 11 Tf 50 ").append(y).append(" Td (").append(esc(l)).append(") Tj ET\n");
            y -= 18;
        }
        String[] objs = {
            "<< /Type /Catalog /Pages 2 0 R >>",
            "<< /Type /Pages /Kids [3 0 R] /Count 1 >>",
            "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] /Contents 4 0 R "
                + "/Resources << /Font << /F1 5 0 R >> >> >>",
            "<< /Length " + content.length() + " >>\nstream\n" + content + "endstream",
            "<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>"
        };
        StringBuilder pdf = new StringBuilder("%PDF-1.4\n");
        int[] offsets = new int[objs.length];
        for (int i = 0; i < objs.length; i++) {
            offsets[i] = pdf.length();
            pdf.append(i + 1).append(" 0 obj\n").append(objs[i]).append("\nendobj\n");
        }
        int xref = pdf.length();
        pdf.append("xref\n0 ").append(objs.length + 1).append("\n0000000000 65535 f \n");
        for (int off : offsets) pdf.append(String.format("%010d 00000 n \n", off));
        pdf.append("trailer\n<< /Size ").append(objs.length + 1).append(" /Root 1 0 R >>\n")
           .append("startxref\n").append(xref).append("\n%%EOF");
        Files.write(file.toPath(), pdf.toString().getBytes(StandardCharsets.ISO_8859_1));
    }

    private static String esc(String s) {
        return s.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)")
                .replaceAll("[^\\x20-\\x7E]", "?");
    }
}
