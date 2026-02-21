package studentSystem.service;

import studentSystem.model.Course;

import java.util.ArrayList;

public class CourseRegistration {
    ArrayList<Course> courseList = new ArrayList<>();

    public void save(Course c) {
        courseList.add(c);
    }

    public void displayAll() {
        for (Course c : courseList) {
            System.out.println("Course ID: " + c.courseID);
            System.out.println("Course Name: " + c.courseName);
            System.out.println("Program: " + c.program);
            System.out.println("--------------------");
        }
    }

    public void updateCourse(String id, String newName) {
        for (Course c : courseList) {
            if (c.courseID.equals(id)) {
                c.courseName = newName;
            }
        }
    }

    public void removeCourse(String id) {
        courseList.removeIf(c -> c.courseID.equals(id));
    }
}