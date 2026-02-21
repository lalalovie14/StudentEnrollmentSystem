package studentSystem.model;

public class Student {
    public String studentID;
    public String studentName;
    public String program;

    public Student(String studentID, String studentName, String program) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.program = program;
    }
}