package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.exception.*;
import edu.ccrm.io.FileService;
import edu.ccrm.service.*;
import edu.ccrm.util.DirectorySizeCalculator;

import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class MainMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final DataStore dataStore = new DataStore();
    private final EnrollmentService enrollmentService = new EnrollmentService(dataStore);
    private final FileService fileService = new FileService();

    public void run() {
        printPlatformSummary();
        seedData();

        boolean exit = false;
        while (!exit) {
            printMenu();
            // Using try-catch to handle non-integer input gracefully
            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> manageStudents();
                    case 2 -> manageCourses();
                    case 3 -> manageEnrollments();
                    case 4 -> manageFiles();
                    case 5 -> runReports();
                    case 0 -> exit = true;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        System.out.println("Exiting CCRM. Goodbye!");
    }

    private void printMenu() {
        System.out.println("\n--- Campus Course & Records Manager ---");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Manage Enrollments & Grades");
        System.out.println("4. File Operations");
        System.out.println("5. View Reports");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    // ... (manageStudents, manageCourses, manageEnrollments methods remain the same) ...
    private void manageStudents() {
        System.out.println("\n-- Student Management --");
        System.out.println("1. List All Students");
        System.out.println("2. View Student Profile & Transcript");
        System.out.print("Choose an option: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            dataStore.getAllStudents().forEach(System.out::println);
        } else if (choice == 2) {
            System.out.print("Enter Student Registration No: ");
            String regNo = scanner.nextLine();
            dataStore.getStudent(regNo)
                    .ifPresentOrElse(
                            student -> System.out.println(student.generateTranscript()),
                            () -> System.out.println("Student not found.")
                    );
        }
    }

    private void manageCourses() {
        System.out.println("\n-- Course Management --");
        System.out.println("1. List All Courses");
        System.out.println("2. Search/Filter Courses");
        System.out.print("Choose an option: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            dataStore.getAllCourses().forEach(System.out::println);
        } else if (choice == 2) {
            System.out.print("Enter department to filter by (or leave blank): ");
            String dept = scanner.nextLine();

            List<Course> filteredCourses = dataStore.getAllCourses().stream()
                    .filter(c -> dept.isEmpty() || c.getDepartment().equalsIgnoreCase(dept))
                    .collect(Collectors.toList());

            System.out.println("Filtered Courses:");
            filteredCourses.forEach(System.out::println);
        }
    }

    private void manageEnrollments() {
        System.out.println("\n-- Enrollment & Grading --");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. Assign Grade");
        System.out.print("Choose an option: ");
        int choice = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Student Registration No: ");
        String regNo = scanner.nextLine();
        System.out.print("Enter Course Code: ");
        String courseCode = scanner.nextLine();

        if (choice == 1) {
            try {
                enrollmentService.enrollStudentInCourse(regNo, courseCode);
            } catch (StudentNotFoundException | CourseNotFoundException e) {
                System.err.println("Error: " + e.getMessage());
            } catch (DuplicateEnrollmentException | MaxCreditLimitExceededException e) {
                System.err.println("Enrollment failed: " + e.getMessage());
            }
        } else if (choice == 2) {
            System.out.print("Enter Grade (S, A, B, C, D, E, F): ");
            String gradeStr = scanner.nextLine().toUpperCase();
            try {
                Grade grade = Grade.valueOf(gradeStr);
                enrollmentService.assignGrade(regNo, courseCode, grade);
            } catch (IllegalArgumentException e) {
                System.err.println("Invalid grade entered.");
            } catch (StudentNotFoundException | CourseNotFoundException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    // ====================================================================
    // UPDATED METHOD: Now includes an option to import courses
    // ====================================================================
    private void manageFiles() {
        System.out.println("\n-- File Operations --");
        System.out.println("1. Import Students from CSV");
        System.out.println("2. Import Courses from CSV"); // <-- New Option
        System.out.println("3. Export Students to CSV");
        System.out.println("4. Create Backup");
        System.out.println("5. Show Backup Size (Recursive)");
        System.out.print("Choose an option: ");
        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1 -> fileService.importStudents(dataStore, "students_import.csv");
            case 2 -> fileService.importCourses(dataStore, "courses_import.csv"); // <-- New Case
            case 3 -> fileService.exportStudents(dataStore);
            case 4 -> fileService.backupData();
            case 5 -> {
                long size = DirectorySizeCalculator.calculateSize(
                        Paths.get(AppConfig.getInstance().getDataFolderPath(), AppConfig.getInstance().getBackupsFolderName())
                );
                System.out.printf("Total size of backups directory: %.2f KB\n", size / 1024.0);
            }
            default -> System.out.println("Invalid option for file management.");
        }
    }

    private void runReports() {
        System.out.println("\n-- Reports --");
        System.out.println("Top 3 Students by GPA:");
        dataStore.getAllStudents().stream()
                .sorted(Comparator.comparingDouble(Student::computeGpa).reversed())
                .limit(3)
                .forEach(s -> System.out.printf("  - %s (GPA: %.2f)\n", s.getFullName(), s.computeGpa()));
    }

    private void printPlatformSummary() {
        System.out.println("--- Java Platform Quick Summary ---");
        System.out.println(" * Java SE (Standard Edition): For desktop and server applications. This project is built on SE.");
        System.out.println(" * Java ME (Micro Edition): For small devices and embedded systems.");
        System.out.println(" * Java EE (Enterprise Edition): Extends SE for large-scale, distributed enterprise applications.");
        System.out.println("------------------------------------");
    }

    private void seedData() {
        Student s1 = new Student("Alice Johnson", "alice@test.com", LocalDate.of(2002, 5, 21), "S001");
        Student s2 = new Student("Bob Williams", "bob@test.com", LocalDate.of(2003, 1, 15), "S002");
        dataStore.addStudent(s1);
        dataStore.addStudent(s2);

        Course c1 = new Course.CourseBuilder("CS101", "Intro to Programming")
                .credits(3).department("CSE").semester(Semester.FALL).instructor("Dr. Smith").build();
        Course c2 = new Course.CourseBuilder("MA201", "Calculus II")
                .credits(4).department("MATH").semester(Semester.FALL).build();
        dataStore.addCourse(c1);
        dataStore.addCourse(c2);

        System.out.println("Initial data has been loaded.");
    }

    public static void main(String[] args) {
        System.out.println("Welcome to CCRM! Loading...");
        MainMenu menu = new MainMenu();
        menu.run();
    }
}