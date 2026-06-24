package oopmastery;

import java.util.ArrayList;
import java.util.List;

public class Question04_Course {

    private String courseName;
    private List<Question04_Student> students;

    public Question04_Course(String courseName) {
        // TODO:
        // Store the course name
        this.courseName = courseName;
        // Create the student list
        this.students = new ArrayList<>();
    }

    public void enroll(Question04_Student student) {
        // TODO:
        // Add the student to the course
        students.add(student);
    }

    public int studentCount() {
        // TODO:
        return students.size();
    }

    public String getCourseName() {
        // TODO:
        return courseName;
    }
}