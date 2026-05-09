package studentSystems;

import studentSystems.exception.DuplicateEnrollmentException;
import studentSystems.exception.DuplicateRecordException;
import studentSystems.exception.InvalidPaymentAmountException;
import studentSystems.exception.PrerequisiteNotMetException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.exception.SectionFullException;
import studentSystems.model.Course;
import studentSystems.model.Department;
import studentSystems.model.Instructor;
import studentSystems.model.Section;
import studentSystems.model.Student;
import studentSystems.service.ICourseService;
import studentSystems.service.IEnrollmentService;
import studentSystems.service.IInstructorService;
import studentSystems.service.IStudentService;
import studentSystems.service.ITuitionService;
import studentSystems.service.impl.CourseServiceImpl;
import studentSystems.service.impl.EnrollmentServiceImpl;
import studentSystems.service.impl.InstructorServiceImpl;
import studentSystems.service.impl.StudentServiceImpl;
import studentSystems.service.impl.TuitionServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        IStudentService studentService = new StudentServiceImpl();
        IInstructorService instructorService = new InstructorServiceImpl();
        ICourseService courseService = new CourseServiceImpl();
        IEnrollmentService enrollmentService = new EnrollmentServiceImpl();
        ITuitionService tuitionService = new TuitionServiceImpl();

        Department ccs = new Department("D01", "College of Computer Studies");
        enrollmentService.addDepartment(ccs);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose option: ");

            try {
                switch (choice) {
                    case 1 -> addStudent(studentService);
                    case 2 -> updateStudent(studentService);
                    case 3 -> removeStudent(studentService);
                    case 4 -> listStudents(studentService);
                    case 5 -> addInstructor(instructorService);
                    case 6 -> updateInstructor(instructorService);
                    case 7 -> removeInstructor(instructorService);
                    case 8 -> listInstructors(instructorService);
                    case 9 -> addCourse(courseService);
                    case 10 -> updateCourse(courseService);
                    case 11 -> removeCourse(courseService);
                    case 12 -> listCourses(courseService);
                    case 13 -> createSection(ccs, courseService);
                    case 14 -> assignInstructorToSection(ccs, instructorService);
                    case 15 -> enrollStudent(ccs, studentService, enrollmentService);
                    case 16 -> calculateTuition(studentService, courseService, tuitionService);
                    case 17 -> makePayment(studentService, tuitionService);
                    case 18 -> viewHierarchy(enrollmentService);
                    case 19 -> addCoursePrerequisite(courseService);
                    case 20 -> markStudentCompletedCourse(studentService);
                    case 21 -> setScholarship(studentService);
                    case 22 -> viewPaymentStatus(studentService, tuitionService);
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }

        System.out.println("System closed.");
    }

    private static void printMenu() {
        System.out.println("\n=== Interface-Driven Enrollment System ===");
        System.out.println("1  - Add Student");
        System.out.println("2  - Update Student");
        System.out.println("3  - Remove Student");
        System.out.println("4  - List Students");
        System.out.println("5  - Add Instructor");
        System.out.println("6  - Update Instructor");
        System.out.println("7  - Remove Instructor");
        System.out.println("8  - List Instructors");
        System.out.println("9  - Add Course");
        System.out.println("10 - Update Course");
        System.out.println("11 - Remove Course");
        System.out.println("12 - List Courses");
        System.out.println("13 - Create Section");
        System.out.println("14 - Assign Instructor to Section");
        System.out.println("15 - Enroll Student in Section");
        System.out.println("16 - Calculate Tuition");
        System.out.println("17 - Make Payment");
        System.out.println("18 - View Department Hierarchy");
        System.out.println("19 - Add Course Prerequisite");
        System.out.println("20 - Mark Student Completed Course");
        System.out.println("21 - Set Student Scholarship Discount");
        System.out.println("22 - View Student Payment Status");
        System.out.println("0  - Exit");
    }

    private static void addStudent(IStudentService studentService) throws DuplicateRecordException {
        String id = readText("Student ID: ");
        String name = readText("Full Name: ");
        String program = readText("Program: ");
        int year = readInt("Year Level: ");
        studentService.addStudent(new Student(id, name, program, year));
        System.out.println("Student added.");
    }

    private static void updateStudent(IStudentService studentService) throws RecordNotFoundException {
        String id = readText("Student ID to update: ");
        String name = readText("New Full Name: ");
        String program = readText("New Program: ");
        int year = readInt("New Year Level: ");
        studentService.updateStudent(new Student(id, name, program, year));
        System.out.println("Student updated.");
    }

    private static void removeStudent(IStudentService studentService) throws RecordNotFoundException {
        String id = readText("Student ID to remove: ");
        studentService.removeStudent(id);
        System.out.println("Student removed.");
    }

    private static void listStudents(IStudentService studentService) {
        for (Student student : studentService.getAllStudents()) {
            System.out.println(student.getStudentId() + " | " + student.getFullName() + " | " + student.getProgram()
                    + " | scholarship: " + student.getScholarshipDiscountPercent() + "%");
        }
    }

    private static void addInstructor(IInstructorService instructorService) throws DuplicateRecordException {
        String id = readText("Instructor ID: ");
        String name = readText("Full Name: ");
        String specialization = readText("Specialization: ");
        instructorService.addInstructor(new Instructor(id, name, specialization));
        System.out.println("Instructor added.");
    }

    private static void listInstructors(IInstructorService instructorService) {
        for (Instructor instructor : instructorService.getAllInstructors()) {
            System.out.println(instructor.getInstructorId() + " | " + instructor.getFullName() + " | " + instructor.getSpecialization());
        }
    }

    private static void updateInstructor(IInstructorService instructorService) throws RecordNotFoundException {
        String id = readText("Instructor ID to update: ");
        String name = readText("New Full Name: ");
        String specialization = readText("New Specialization: ");
        instructorService.updateInstructor(new Instructor(id, name, specialization));
        System.out.println("Instructor updated.");
    }

    private static void removeInstructor(IInstructorService instructorService) throws RecordNotFoundException {
        String id = readText("Instructor ID to remove: ");
        instructorService.removeInstructor(id);
        System.out.println("Instructor removed.");
    }

    private static void addCourse(ICourseService courseService) throws DuplicateRecordException {
        String id = readText("Course ID: ");
        String name = readText("Course Name: ");
        int units = readInt("Units: ");
        courseService.addCourse(new Course(id, name, units));
        System.out.println("Course added.");
    }

    private static void updateCourse(ICourseService courseService) throws RecordNotFoundException {
        String id = readText("Course ID to update: ");
        String name = readText("New Course Name: ");
        int units = readInt("New Units: ");
        courseService.updateCourse(new Course(id, name, units));
        System.out.println("Course updated.");
    }

    private static void removeCourse(ICourseService courseService) throws RecordNotFoundException {
        String id = readText("Course ID to remove: ");
        courseService.removeCourse(id);
        System.out.println("Course removed.");
    }

    private static void listCourses(ICourseService courseService) {
        for (Course course : courseService.getAllCourses()) {
            System.out.println(course.getCourseId() + " | " + course.getCourseName() + " | units: " + course.getUnits()
                    + " | prereq: " + course.getPrerequisiteCourseIds());
        }
    }

    private static void createSection(Department department, ICourseService courseService) throws RecordNotFoundException {
        String sectionId = readText("Section ID: ");
        String sectionName = readText("Section Name: ");
        String courseId = readText("Course ID for this section: ");
        int maxCapacity = readInt("Max capacity: ");

        Course course = courseService.findCourse(courseId);
        if (course == null) {
            throw new RecordNotFoundException("Course not found: " + courseId);
        }

        department.getSections().add(new Section(sectionId, sectionName, maxCapacity, course));
        System.out.println("Section created.");
    }

    private static void assignInstructorToSection(Department department, IInstructorService instructorService)
            throws RecordNotFoundException {
        String sectionId = readText("Section ID: ");
        String instructorId = readText("Instructor ID: ");
        Section section = findSection(department, sectionId);
        instructorService.assignInstructorToSection(instructorId, section);
        System.out.println("Instructor assigned.");
    }

    private static void enrollStudent(Department department, IStudentService studentService, IEnrollmentService enrollmentService)
            throws RecordNotFoundException, SectionFullException, DuplicateEnrollmentException, PrerequisiteNotMetException {
        String sectionId = readText("Section ID: ");
        String studentId = readText("Student ID: ");

        Section section = findSection(department, sectionId);
        Student student = studentService.findStudent(studentId);
        if (student == null) {
            throw new RecordNotFoundException("Student not found: " + studentId);
        }

        enrollmentService.enrollStudentInSection(student, section);
        System.out.println("Student enrolled.");
    }

    private static void calculateTuition(IStudentService studentService, ICourseService courseService, ITuitionService tuitionService)
            throws RecordNotFoundException {
        String studentId = readText("Student ID: ");
        Student student = studentService.findStudent(studentId);
        if (student == null) {
            throw new RecordNotFoundException("Student not found: " + studentId);
        }

        List<Course> courses = new ArrayList<>(courseService.getAllCourses());
        if (courses.isEmpty()) {
            System.out.println("No courses available for fee calculation.");
            return;
        }
        double total = tuitionService.calculateFee(student, courses);
        System.out.printf("Total tuition for %s: %.2f%n", student.getFullName(), total);
    }

    private static void makePayment(IStudentService studentService, ITuitionService tuitionService)
            throws RecordNotFoundException, InvalidPaymentAmountException {
        String studentId = readText("Student ID: ");
        Student student = studentService.findStudent(studentId);
        if (student == null) {
            throw new RecordNotFoundException("Student not found: " + studentId);
        }

        double amount = readDouble("Payment amount: ");
        tuitionService.makePayment(studentId, amount);
        double remaining = tuitionService.getRemainingBalance(studentId);
        System.out.printf("Payment accepted. Remaining balance: %.2f%n", remaining);
    }

    private static void viewHierarchy(IEnrollmentService enrollmentService) throws RecordNotFoundException {
        String departmentId = readText("Department ID (e.g. D01): ");
        Department department = enrollmentService.viewDepartmentHierarchy(departmentId);
        System.out.println("\nDepartment: " + department.getDepartmentName());

        for (Section section : department.getSections()) {
            String instructorName = section.getAssignedInstructor() == null
                    ? "No instructor assigned"
                    : section.getAssignedInstructor().getFullName();

            System.out.println("  Section: " + section.getSectionName() + " (capacity "
                    + section.getEnrolledStudents().size() + "/" + section.getMaxCapacity() + ")");
            System.out.println("    Course: " + section.getCourse().getCourseName());
            System.out.println("    Instructor: " + instructorName);
            System.out.println("    Students:");

            if (section.getEnrolledStudents().isEmpty()) {
                System.out.println("      - None");
            } else {
                for (Student student : section.getEnrolledStudents()) {
                    System.out.println("      - " + student.getStudentId() + " " + student.getFullName());
                }
            }
        }
    }

    private static Section findSection(Department department, String sectionId) throws RecordNotFoundException {
        for (Section section : department.getSections()) {
            if (section.getSectionId().equalsIgnoreCase(sectionId)) {
                return section;
            }
        }
        throw new RecordNotFoundException("Section not found: " + sectionId);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(SCANNER.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(SCANNER.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    private static void addCoursePrerequisite(ICourseService courseService) throws RecordNotFoundException {
        String courseId = readText("Course ID: ");
        String prerequisiteId = readText("Prerequisite course ID: ");
        Course course = courseService.findCourse(courseId);
        if (course == null) {
            throw new RecordNotFoundException("Course not found: " + courseId);
        }
        if (!course.getPrerequisiteCourseIds().contains(prerequisiteId)) {
            course.getPrerequisiteCourseIds().add(prerequisiteId);
        }
        System.out.println("Prerequisite added.");
    }

    private static void markStudentCompletedCourse(IStudentService studentService) throws RecordNotFoundException {
        String studentId = readText("Student ID: ");
        String courseId = readText("Completed course ID: ");
        Student student = studentService.findStudent(studentId);
        if (student == null) {
            throw new RecordNotFoundException("Student not found: " + studentId);
        }
        if (!student.getCompletedCourseIds().contains(courseId)) {
            student.getCompletedCourseIds().add(courseId);
        }
        System.out.println("Completed course recorded.");
    }

    private static void setScholarship(IStudentService studentService) throws RecordNotFoundException {
        String studentId = readText("Student ID: ");
        Student student = studentService.findStudent(studentId);
        if (student == null) {
            throw new RecordNotFoundException("Student not found: " + studentId);
        }
        double discount = readDouble("Scholarship discount percent (0-100): ");
        if (discount < 0 || discount > 100) {
            System.out.println("Invalid discount. Must be between 0 and 100.");
            return;
        }
        student.setScholarshipDiscountPercent(discount);
        System.out.println("Scholarship updated.");
    }

    private static void viewPaymentStatus(IStudentService studentService, ITuitionService tuitionService)
            throws RecordNotFoundException {
        String studentId = readText("Student ID: ");
        Student student = studentService.findStudent(studentId);
        if (student == null) {
            throw new RecordNotFoundException("Student not found: " + studentId);
        }
        System.out.println("Payment status: " + tuitionService.getPaymentStatus(studentId));
    }
}
