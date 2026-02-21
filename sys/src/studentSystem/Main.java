package studentSystem;

import studentSystem.model.Course;
import studentSystem.model.Student;
import studentSystem.service.CourseRegistration;
import studentSystem.service.StudentRegistration;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentRegistration studService = new StudentRegistration();
        CourseRegistration courseService = new CourseRegistration();

        boolean running = true;

        while (running) {
            System.out.println("(1) Save Student");
            System.out.println("(2) Display Student");
            System.out.println("(3) Update Student");
            System.out.println("(4) Remove Student");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Program: ");
                    String prog = sc.nextLine();
                    studService.saveStudent(new Student(id, name, prog));
                    break;

                case 2:
                    System.out.println("\n--- STUDENT LIST ---");
                    studService.displayAllStudent();
                    break;

                case 3:
                    System.out.print("Enter Student ID to Update: ");
                    String upId = sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Program: ");
                    String newProg = sc.nextLine();
                    studService.updateStudent(upId, newName, newProg);
                    break;

                case 4:
                    System.out.print("Enter Student ID to Remove: ");
                    String remId = sc.nextLine();
                    studService.removeStudent(remId);
                    break;

                case 5:
                    System.out.print("Enter Course ID: ");
                    String cId = sc.nextLine();
                    System.out.print("Enter Course Name: ");
                    String cName = sc.nextLine();
                    System.out.print("Enter Program: ");
                    String cProg = sc.nextLine();
                    courseService.save(new Course(cId, cName, cProg));
                    break;

                case 6:
                    System.out.println("\n--- COURSE LIST ---");
                    courseService.displayAll();
                    break;

                case 0:
                    System.out.println("Exiting System...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");



            }
        }
    }
}