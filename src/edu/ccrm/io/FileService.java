package edu.ccrm.io;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.service.DataStore;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileService {
    private final AppConfig config = AppConfig.getInstance();
    private final Path dataDir = Paths.get(config.getDataFolderPath());
    private final Path exportsDir = dataDir.resolve(config.getExportsFolderName());
    private final Path backupsDir = dataDir.resolve(config.getBackupsFolderName());

    public FileService() {
        try {
            Files.createDirectories(dataDir);
            Files.createDirectories(exportsDir);
            Files.createDirectories(backupsDir);
        } catch (IOException e) {
            System.err.println("Error initializing data directories: " + e.getMessage());
        }
    }

    // Imports students from a CSV-like file
    public void importStudents(DataStore dataStore, String filename) {
        Path file = dataDir.resolve(filename);
        try (Stream<String> lines = Files.lines(file)) { // Using Streams to read file
            lines.skip(1) // Skip header
                    .map(line -> line.split(","))
                    .forEach(parts -> {
                        Student student = new Student(parts[0], parts[1], LocalDate.parse(parts[2]), parts[3]);
                        dataStore.addStudent(student);
                    });
            System.out.println("✅ Students imported successfully from " + filename);
        } catch (IOException e) {
            System.err.println("❌ Error importing students: " + e.getMessage());
        }
    }

    // ====================================================================
    // NEW METHOD: Imports courses from a CSV file
    // ====================================================================
    public void importCourses(DataStore dataStore, String filename) {
        Path file = dataDir.resolve(filename);
        if (Files.notExists(file)) {
            System.err.println("❌ Error: Course import file not found at " + file);
            return;
        }

        try (Stream<String> lines = Files.lines(file)) {
            lines.skip(1) // Skip header
                    .map(line -> line.split(","))
                    .forEach(parts -> {
                        try {
                            String code = parts[0];
                            String title = parts[1];
                            int credits = Integer.parseInt(parts[2]);
                            String department = parts[3];
                            Semester semester = Semester.valueOf(parts[4].toUpperCase());

                            Course course = new Course.CourseBuilder(code, title)
                                    .credits(credits)
                                    .department(department)
                                    .semester(semester)
                                    .build();
                            dataStore.addCourse(course);
                        } catch (NumberFormatException e) {
                            System.err.println("❌ Skipping course due to invalid number format: " + parts[2]);
                        } catch (IllegalArgumentException e) {
                            System.err.println("❌ Skipping course due to invalid semester: " + parts[4]);
                        }
                    });
            System.out.println("✅ Courses imported successfully from " + filename);
        } catch (IOException e) {
            System.err.println("❌ Error importing courses: " + e.getMessage());
        }
    }

    // Exports current student data to a file
    public void exportStudents(DataStore dataStore) {
        Path file = exportsDir.resolve("students_export.csv");
        List<String> lines = dataStore.getAllStudents().stream()
                .map(s -> String.join(",", s.getFullName(), s.getEmail(), s.getDateOfBirth().toString(), s.getRegNo()))
                .collect(Collectors.toList());
        lines.add(0, "fullName,email,dateOfBirth,regNo"); // Header

        try {
            Files.write(file, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("✅ Students exported successfully to " + file);
        } catch (IOException e) {
            System.err.println("❌ Error exporting students: " + e.getMessage());
        }
    }

    // Creates a timestamped backup of the exports folder
    public void backupData() {
        String timestamp = LocalDateTime.now().format(config.getBackupTimestampFormatter());
        Path backupTargetDir = backupsDir.resolve("backup_" + timestamp);

        try {
            if (Files.notExists(exportsDir) || !Files.isDirectory(exportsDir)) {
                System.out.println("Exports directory does not exist. Nothing to back up.");
                return;
            }
            Files.createDirectory(backupTargetDir);

            try (Stream<Path> stream = Files.walk(exportsDir)) {
                stream.forEach(source -> {
                    try {
                        Path destination = backupTargetDir.resolve(exportsDir.relativize(source));
                        if (Files.isDirectory(source)) {
                            Files.createDirectories(destination);
                        } else {
                            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
                        }
                    } catch (IOException e) {
                        System.err.println("Failed to copy " + source + ": " + e.getMessage());
                    }
                });
            }
            System.out.println("✅ Backup created successfully at: " + backupTargetDir);
        } catch (IOException e) {
            System.err.println("❌ Error creating backup: " + e.getMessage());
        }
    }
}