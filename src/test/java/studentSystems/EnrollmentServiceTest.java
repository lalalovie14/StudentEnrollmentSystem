package studentSystems;

import org.junit.jupiter.api.Test;
import studentSystems.exception.DuplicateEnrollmentException;
import studentSystems.exception.SectionFullException;
import studentSystems.model.Course;
import studentSystems.model.Section;
import studentSystems.model.Student;
import studentSystems.service.IEnrollmentService;
import studentSystems.service.impl.EnrollmentServiceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EnrollmentServiceTest {

    @Test
    void testEnrollStudent_SectionIsFull_FailsToEnroll() throws Exception {
        Section section = new Section("SEC-1", "BSIT-1A", 2, new Course("CC101", "Intro to Computing", 3));
        Student student1 = new Student("S01", "Alice", "BSIT", 1);
        Student student2 = new Student("S02", "Bob", "BSIT", 1);
        Student student3 = new Student("S03", "Charlie", "BSIT", 1);
        IEnrollmentService enrollmentService = new EnrollmentServiceImpl();

        enrollmentService.enrollStudentInSection(student1, section);
        enrollmentService.enrollStudentInSection(student2, section);

        assertThrows(SectionFullException.class, () -> enrollmentService.enrollStudentInSection(student3, section));
        assertEquals(2, section.getEnrolledStudents().size());
    }

    @Test
    void testEnrollStudent_DuplicateStudent_FailsToEnroll() throws Exception {
        Section section = new Section("SEC-1", "BSIT-1A", 2, new Course("CC101", "Intro to Computing", 3));
        Student student = new Student("S01", "Alice", "BSIT", 1);
        IEnrollmentService enrollmentService = new EnrollmentServiceImpl();

        enrollmentService.enrollStudentInSection(student, section);

        assertThrows(DuplicateEnrollmentException.class, () -> enrollmentService.enrollStudentInSection(student, section));
        assertEquals(1, section.getEnrolledStudents().size());
    }
}
