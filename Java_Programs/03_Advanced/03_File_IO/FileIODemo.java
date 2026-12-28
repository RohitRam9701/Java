/**
 * TOPIC: File I/O
 *
 * HOW TO RUN:
 *   javac FileIODemo.java
 *   java FileIODemo
 *
 * KEY CONCEPTS:
 *   - Write to a file: FileWriter, BufferedWriter, PrintWriter
 *   - Read from a file: FileReader, BufferedReader
 *   - Modern NIO.2: Files, Path, Paths (Java 7+)
 *   - try-with-resources: auto-closes streams
 *   - Check file existence, create, delete
 */
import java.io.*;
import java.nio.file.*;
import java.util.List;

public class FileIODemo {

    public static void main(String[] args) {

        String filePath = "sample.txt";

        // ── WRITE TO FILE (BufferedWriter) ────────────────────────────────
        System.out.println("=== Writing to File ===");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("Line 1: Hello from Java File I/O!");
            writer.newLine();
            writer.write("Line 2: Learning file handling.");
            writer.newLine();
            writer.write("Line 3: BufferedWriter is efficient.");
            writer.newLine();
            writer.write("Line 4: try-with-resources auto-closes the stream.");
            System.out.println("File written successfully: " + filePath);
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }

        // ── READ FROM FILE (BufferedReader) ───────────────────────────────
        System.out.println("\n=== Reading File Line by Line ===");
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNum = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println(lineNum++ + ": " + line);
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }

        // ── APPEND TO FILE ────────────────────────────────────────────────
        System.out.println("\n=== Appending to File ===");
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath, true))) {
            pw.println("Line 5: Appended line using PrintWriter.");
            pw.println("Line 6: append=true means we don't overwrite.");
            System.out.println("Appended 2 lines.");
        } catch (IOException e) {
            System.err.println("Append error: " + e.getMessage());
        }

        // ── NIO.2 — Files & Paths (modern approach) ───────────────────────
        System.out.println("\n=== NIO.2: Files.readAllLines ===");
        Path path = Path.of(filePath);
        try {
            List<String> allLines = Files.readAllLines(path);
            allLines.forEach(line -> System.out.println("  " + line));
            System.out.println("Total lines: " + allLines.size());
        } catch (IOException e) {
            System.err.println("NIO read error: " + e.getMessage());
        }

        // ── NIO.2 — Write all at once ─────────────────────────────────────
        System.out.println("\n=== NIO.2: Files.writeString ===");
        Path nioPath = Path.of("nio_output.txt");
        String content = "NIO.2 makes file I/O cleaner.\nThis is line 2.\nThis is line 3.";
        try {
            Files.writeString(nioPath, content);
            System.out.println("Written via Files.writeString to: " + nioPath);
            System.out.println("Content:\n" + Files.readString(nioPath));
        } catch (IOException e) {
            System.err.println("NIO write error: " + e.getMessage());
        }

        // ── FILE METADATA ─────────────────────────────────────────────────
        System.out.println("\n=== File Metadata ===");
        File file = new File(filePath);
        System.out.println("Name:       " + file.getName());
        System.out.println("Path:       " + file.getAbsolutePath());
        System.out.println("Exists:     " + file.exists());
        System.out.println("Size:       " + file.length() + " bytes");
        System.out.println("Can read:   " + file.canRead());
        System.out.println("Can write:  " + file.canWrite());
        System.out.println("Is file:    " + file.isFile());
        System.out.println("Is dir:     " + file.isDirectory());

        // ── CREATE & DELETE ───────────────────────────────────────────────
        System.out.println("\n=== Create & Delete ===");
        File tempFile = new File("temp_delete_me.txt");
        try {
            boolean created = tempFile.createNewFile();
            System.out.println("Created temp file: " + created);
            boolean deleted = tempFile.delete();
            System.out.println("Deleted temp file: " + deleted);
        } catch (IOException e) {
            System.err.println("File create/delete error: " + e.getMessage());
        }

        // ── DIRECTORY OPERATIONS ──────────────────────────────────────────
        System.out.println("\n=== Directory Operations ===");
        File dir = new File("testDir");
        if (dir.mkdir()) {
            System.out.println("Directory created: " + dir.getName());
        }
        // List files in current directory
        File currentDir = new File(".");
        String[] filesInDir = currentDir.list();
        System.out.println("Files in current directory:");
        if (filesInDir != null) {
            for (String f : filesInDir) {
                System.out.println("  " + f);
            }
        }
        dir.delete(); // clean up

        // ── CLEANUP created files ─────────────────────────────────────────
        new File(filePath).delete();
        new File("nio_output.txt").delete();
        System.out.println("\nCleanup done — demo files removed.");
    }
}
