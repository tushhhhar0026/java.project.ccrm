package edu.ccrm.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Enrollment {
    private Student student;
    private Course course;
    private Grade grade;
    private final LocalDateTime enrollmentDate;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = LocalDateTime.now(); // Using Date/Time API [cite: 94]
    }

    @Override
    public String toString() { // Used for polymorphic transcript generation [cite: 28]
        String gradeStr = (grade == null) ? "In Progress" : grade.toString();
        return String.format("  - %s (%s): %s", course.getTitle(), course.getCode(), gradeStr);
    }

    // Getters and Setters
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public Grade getGrade() { return grade; }
    public void setGrade(Grade grade) { this.grade = grade; }
    public LocalDateTime getEnrollmentDate() { return enrollmentDate; }
}