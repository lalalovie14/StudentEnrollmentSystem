package studentSystems.service.impl;

import studentSystems.exception.DuplicateEnrollmentException;
import studentSystems.exception.PrerequisiteNotMetException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.exception.SectionFullException;
import studentSystems.model.Department;
import studentSystems.model.Section;
import studentSystems.model.Student;
import studentSystems.service.IEnrollmentService;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentServiceImpl implements IEnrollmentService {
    private final List<Department> departments = new ArrayList<>();

    @Override
    public void enrollStudentInSection(Student student, Section section)
            throws SectionFullException, DuplicateEnrollmentException, PrerequisiteNotMetException {
        for (Student enrolled : section.getEnrolledStudents()) {
            if (enrolled.getStudentId().equalsIgnoreCase(student.getStudentId())) {
                throw new DuplicateEnrollmentException("Student is already enrolled in section " + section.getSectionName());
            }
        }

        for (String prerequisiteId : section.getCourse().getPrerequisiteCourseIds()) {
            if (!student.getCompletedCourseIds().contains(prerequisiteId)) {
                throw new PrerequisiteNotMetException(
                        "Enrollment failed: missing prerequisite " + prerequisiteId + " for " + section.getCourse().getCourseId());
            }
        }

        if (section.getEnrolledStudents().size() >= section.getMaxCapacity()) {
            throw new SectionFullException("Enrollment failed: " + section.getSectionName() + " is currently full.");
        }
        section.getEnrolledStudents().add(student);
    }

    @Override
    public Department viewDepartmentHierarchy(String departmentId) throws RecordNotFoundException {
        for (Department department : departments) {
            if (department.getDepartmentId().equalsIgnoreCase(departmentId)) {
                return department;
            }
        }
        throw new RecordNotFoundException("Department not found: " + departmentId);
    }

    @Override
    public void addDepartment(Department department) {
        departments.add(department);
    }

    public List<Department> getAllDepartments() {
        return new ArrayList<>(departments);
    }
}
