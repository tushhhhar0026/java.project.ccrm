package edu.ccrm.domain;

import edu.ccrm.config.AppConfig; // For Singleton demo

public class Course {
    private String code;
    private String title;
    private int credits;
    private String instructor; // Simplified for this example
    private Semester semester;
    private String department;

    // Private constructor to enforce builder usage
    private Course(CourseBuilder builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.credits = builder.credits;
        this.instructor = builder.instructor;
        this.semester = builder.semester;
        this.department = builder.department;
    }

    // Static nested Builder class [cite: 67, 81]
    public static class CourseBuilder {
        private String code;
        private String title;
        private int credits;
        private String instructor = "TBA";
        private Semester semester;
        private String department;

        public CourseBuilder(String code, String title) {
            this.code = code;
            this.title = title;
        }

        public CourseBuilder credits(int credits) {
            // Using an assertion to check for invariants [cite: 89]
            assert credits > 0 && credits <= AppConfig.getInstance().getMaxCreditsPerCourse()
                    : "Credits must be positive and within limit.";
            this.credits = credits;
            return this;
        }

        public CourseBuilder instructor(String instructor) {
            this.instructor = instructor;
            return this;
        }

        public CourseBuilder semester(Semester semester) {
            this.semester = semester;
            return this;
        }

        public CourseBuilder department(String department) {
            this.department = department;
            return this;
        }

        public Course build() {
            return new Course(this);
        }
    }

    @Override
    public String toString() {
        return String.format("Course[%s: %s, %d Credits, Dept: %s, Sem: %s, Prof: %s]",
                code, title, credits, department, semester, instructor);
    }

    // Getters
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public String getInstructor() { return instructor; }
    public Semester getSemester() { return semester; }
    public String getDepartment() { return department; }

    public void setInstructor(String instructor) { this.instructor = instructor; }
}