package edu.ccrm.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Student extends Person {
    private String regNo;
    private StudentStatus status;
    private List<Enrollment> enrolledCourses;
    private final LocalDate registrationDate;

    public Student(String fullName, String email, LocalDate dateOfBirth, String regNo) {
        super(fullName, email, dateOfBirth);
        this.regNo = regNo;
        this.status = StudentStatus.ACTIVE;
        this.enrolledCourses = new ArrayList<>();
        this.registrationDate = LocalDate.now(); // Using Date/Time API [cite: 18]
    }

    // Overriding abstract method
    @Override
    public String getProfile() {
        return String.format("Student ID: %d | RegNo: %s | Name: %s | Status: %s",
                id, regNo, fullName, status);
    }

    public String generateTranscript() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- TRANSCRIPT FOR ").append(fullName).append(" ---\n");
        sb.append(getProfile()).append("\n");
        sb.append("--------------------------------------------------\n");

        // Using Polymorphism via toString() override in Enrollment [cite: 28]
        String coursesStr = enrolledCourses.stream()
                .map(Enrollment::toString)
                .collect(Collectors.joining("\n"));

        sb.append(coursesStr.isEmpty() ? "No courses enrolled." : coursesStr);
        sb.append("\n--------------------------------------------------\n");
        sb.append(String.format("Cumulative GPA: %.2f\n", computeGpa()));

        return sb.toString();
    }

    public double computeGpa() { // Computes GPA [cite: 9]
        double totalPoints = 0;
        int totalCredits = 0;

        for (Enrollment enrollment : enrolledCourses) {
            if (enrollment.getGrade() != null && enrollment.getGrade() != Grade.F) {
                totalPoints += enrollment.getGrade().getPoints() * enrollment.getCourse().getCredits();
                totalCredits += enrollment.getCourse().getCredits();
            }
        }
        return totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
    }

    public void enrollCourse(Enrollment enrollment) {
        this.enrolledCourses.add(enrollment);
    }

    public void unenrollCourse(Course course) {
        this.enrolledCourses.removeIf(e -> e.getCourse().equals(course));
    }

    @Override
    public String toString() { // toString() override [cite: 77]
        return getProfile();
    }

    // Getters and Setters
    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }
    public StudentStatus getStatus() { return status; }
    public void setStatus(StudentStatus status) { this.status = status; }
    public List<Enrollment> getEnrolledCourses() { return new ArrayList<>(enrolledCourses); }
}

enum StudentStatus { ACTIVE, INACTIVE, GRADUATED }