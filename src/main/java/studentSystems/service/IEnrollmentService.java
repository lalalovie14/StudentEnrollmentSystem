package studentSystems.service;

import studentSystems.exception.DuplicateEnrollmentException;
import studentSystems.exception.PrerequisiteNotMetException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.exception.SectionFullException;
import studentSystems.model.Department;
import studentSystems.model.Section;
import studentSystems.model.Student;

public interface IEnrollmentService {
    void enrollStudentInSection(Student student, Section section)
            throws SectionFullException, DuplicateEnrollmentException, PrerequisiteNotMetException;
    Department viewDepartmentHierarchy(String departmentId) throws RecordNotFoundException;
    void addDepartment(Department department);
}
