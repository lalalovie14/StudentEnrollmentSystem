package studentSystems;

import studentSystems.model.Student;
import studentSystems.model.Instructor;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("2024391681", "Raniella Mae", "Information Technology");
        Instructor instructor = new Instructor("INS123", "Prof. Miguel", "Integrative Programming");

        System.out.println("\nEnrollment System Test");
        System.out.println("Student ID: " + student.getPersonID());
        System.out.println("Student Name: " + student.getPersonName());
        System.out.println("Student Program: " + student.getProgram());

        System.out.println("\nInstructor ID: " + instructor.getPersonID());
        System.out.println("Instructor Name: " + instructor.getPersonName());
        System.out.println("Assigned Course: " + instructor.getCourses());
    }
}