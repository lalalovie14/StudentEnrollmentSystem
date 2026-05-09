package studentSystems.model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String studentId;
    private String fullName;
    private String program;
    private int yearLevel;
    private double scholarshipDiscountPercent;
    private List<String> completedCourseIds;

    public Student(String studentId, String fullName, String program, int yearLevel) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.program = program;
        this.yearLevel = yearLevel;
        this.scholarshipDiscountPercent = 0.0;
        this.completedCourseIds = new ArrayList<>();
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public int getYearLevel() {
        return yearLevel;
    }

    public void setYearLevel(int yearLevel) {
        this.yearLevel = yearLevel;
    }

    public double getScholarshipDiscountPercent() {
        return scholarshipDiscountPercent;
    }

    public void setScholarshipDiscountPercent(double scholarshipDiscountPercent) {
        this.scholarshipDiscountPercent = scholarshipDiscountPercent;
    }

    public List<String> getCompletedCourseIds() {
        return completedCourseIds;
    }

    public void setCompletedCourseIds(List<String> completedCourseIds) {
        this.completedCourseIds = completedCourseIds;
    }
}
