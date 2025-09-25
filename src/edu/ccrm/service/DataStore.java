package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Student;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class DataStore {
    // Using Map for efficient lookups
    private final Map<String, Student> studentsByRegNo = new HashMap<>();
    private final Map<String, Course> coursesByCode = new HashMap<>();

    public void addStudent(Student student) {
        studentsByRegNo.put(student.getRegNo(), student);
    }

    public Optional<Student> getStudent(String regNo) {
        return Optional.ofNullable(studentsByRegNo.get(regNo));
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(studentsByRegNo.values());
    }

    public void addCourse(Course course) {
        coursesByCode.put(course.getCode(), course);
    }

    public Optional<Course> getCourse(String code) {
        return Optional.ofNullable(coursesByCode.get(code));
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(coursesByCode.values());
    }
}