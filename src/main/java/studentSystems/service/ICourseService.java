package studentSystems.service;

import studentSystems.exception.DuplicateRecordException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.model.Course;

import java.util.List;

public interface ICourseService {
    void addCourse(Course course) throws DuplicateRecordException;
    void updateCourse(Course course) throws RecordNotFoundException;
    void removeCourse(String courseId) throws RecordNotFoundException;
    List<Course> getAllCourses();
    Course findCourse(String courseId);
}
