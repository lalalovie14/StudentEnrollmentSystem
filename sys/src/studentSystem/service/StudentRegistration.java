package studentSystem.service;

import studentSystem.model.Student;

import java.util.ArrayList;

public class StudentRegistration {
    ArrayList<Student> studentList = new ArrayList<>();

    public void saveStudent(Student s) {
        studentList.add(s);
    }

    public void displayAllStudent() {
        for (Student s : studentList) {
            System.out.println("ID: " + s.studentID);
            System.out.println("Name: " + s.studentName);
            System.out.println("Program: " + s.program);
            System.out.println("--------------------");
        }
    }

    public void updateStudent(String id, String newName, String newProg) {
        for (Student s : studentList) {
            if (s.studentID.equals(id)) {
                s.studentName = newName;
                s.program = newProg;
            }
        }
    }

    public void removeStudent(String id) {
        studentList.removeIf(s -> s.studentID.equals(id));
    }
}