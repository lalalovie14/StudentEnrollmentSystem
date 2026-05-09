package studentSystems.model;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String courseId;
    private String courseName;
    private int units;
    private List<String> prerequisiteCourseIds;

    public Course(String courseId, String courseName, int units) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.units = units;
        this.prerequisiteCourseIds = new ArrayList<>();
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public List<String> getPrerequisiteCourseIds() {
        return prerequisiteCourseIds;
    }

    public void setPrerequisiteCourseIds(List<String> prerequisiteCourseIds) {
        this.prerequisiteCourseIds = prerequisiteCourseIds;
    }
}
