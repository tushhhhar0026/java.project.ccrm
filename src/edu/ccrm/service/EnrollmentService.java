package edu.ccrm.service;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.exception.*;

public class EnrollmentService {
    private final DataStore dataStore;

    public EnrollmentService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public void enrollStudentInCourse(String regNo, String courseCode)
            throws StudentNotFoundException, CourseNotFoundException, DuplicateEnrollmentException, MaxCreditLimitExceededException {

        Student student = dataStore.getStudent(regNo)
                .orElseThrow(() -> new StudentNotFoundException("Student not found: " + regNo));

        Course course = dataStore.getCourse(courseCode)
                .orElseThrow(() -> new CourseNotFoundException("Course not found: " + courseCode));

        // Business Rule 1: Check for duplicate enrollment
        boolean alreadyEnrolled = student.getEnrolledCourses().stream()
                .anyMatch(e -> e.getCourse().getCode().equals(courseCode));
        if (alreadyEnrolled) {
            throw new DuplicateEnrollmentException("Student already enrolled in " + courseCode);
        }

        // Business Rule 2: Check max credits per semester
        int currentCredits = student.getEnrolledCourses().stream()
                .filter(e -> e.getCourse().getSemester() == course.getSemester())
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();

        if (currentCredits + course.getCredits() > AppConfig.getInstance().getMaxCreditsPerSemester()) {
            throw new MaxCreditLimitExceededException("Enrollment exceeds max credits for the semester.");
        }

        Enrollment enrollment = new Enrollment(student, course);
        student.enrollCourse(enrollment);
        System.out.println("Enrollment successful!");
    }

    public void assignGrade(String regNo, String courseCode, Grade grade)
            throws StudentNotFoundException, CourseNotFoundException {

        Student student = dataStore.getStudent(regNo)
                .orElseThrow(() -> new StudentNotFoundException("Student not found: " + regNo));

        // Using a lambda and Optional
        student.getEnrolledCourses().stream()
                .filter(e -> e.getCourse().getCode().equals(courseCode))
                .findFirst()
                .ifPresentOrElse(
                        enrollment -> {
                            enrollment.setGrade(grade);
                            System.out.println("Grade assigned successfully.");
                        },
                        () -> System.out.println("Error: Student is not enrolled in this course.")
                );
    }
}
// Define missing custom exceptions for service layer robustness
class StudentNotFoundException extends RuntimeException { // Unchecked exception [cite: 84]
    public StudentNotFoundException(String message) { super(message); }
}
class CourseNotFoundException extends RuntimeException { // Unchecked exception [cite: 84]
    public CourseNotFoundException(String message) { super(message); }
}