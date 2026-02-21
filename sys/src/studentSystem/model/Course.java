package studentSystem.model;
import java.util.ArrayList;

public class Course {
    public String courseID;
    public String courseName;
    public String program;

    public Course(String courseID, String courseName, String program) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.program = program;
    }
}