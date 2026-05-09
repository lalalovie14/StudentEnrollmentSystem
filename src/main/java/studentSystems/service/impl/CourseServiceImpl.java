package studentSystems.service.impl;

import studentSystems.exception.DuplicateRecordException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.model.Course;
import studentSystems.service.ICourseService;

import java.util.ArrayList;
import java.util.List;

public class CourseServiceImpl implements ICourseService {
    private final List<Course> courses = new ArrayList<>();

    @Override
    public void addCourse(Course course) throws DuplicateRecordException {
        if (findCourse(course.getCourseId()) != null) {
            throw new DuplicateRecordException("Course ID already exists: " + course.getCourseId());
        }
        courses.add(course);
    }

    @Override
    public void updateCourse(Course course) throws RecordNotFoundException {
        Course existing = findCourse(course.getCourseId());
        if (existing == null) {
            throw new RecordNotFoundException("Course not found: " + course.getCourseId());
        }
        existing.setCourseName(course.getCourseName());
        existing.setUnits(course.getUnits());
    }

    @Override
    public void removeCourse(String courseId) throws RecordNotFoundException {
        Course existing = findCourse(courseId);
        if (existing == null) {
            throw new RecordNotFoundException("Course not found: " + courseId);
        }
        courses.remove(existing);
    }

    @Override
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public Course findCourse(String courseId) {
        for (Course course : courses) {
            if (course.getCourseId().equalsIgnoreCase(courseId)) {
                return course;
            }
        }
        return null;
    }
}
