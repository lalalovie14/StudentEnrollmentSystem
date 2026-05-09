package studentSystems;

import org.junit.jupiter.api.Test;
import studentSystems.exception.PrerequisiteNotMetException;
import studentSystems.model.Course;
import studentSystems.model.Section;
import studentSystems.model.Student;
import studentSystems.service.IEnrollmentService;
import studentSystems.service.ITuitionService;
import studentSystems.service.impl.EnrollmentServiceImpl;
import studentSystems.service.impl.TuitionServiceImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AdvancedFeaturesTest {

    @Test
    void testEnrollment_PrerequisiteNotCompleted_ThrowsException() {
        Course advancedCourse = new Course("CC201", "Data Structures", 3);
        advancedCourse.getPrerequisiteCourseIds().add("CC101");
        Section section = new Section("SEC-2", "BSIT-2A", 30, advancedCourse);
        Student student = new Student("S01", "Alice", "BSIT", 2);
        IEnrollmentService enrollmentService = new EnrollmentServiceImpl();

        assertThrows(PrerequisiteNotMetException.class,
                () -> enrollmentService.enrollStudentInSection(student, section));
    }

    @Test
    void testTuitionCalculation_WithScholarship_AppliesDiscount() {
        ITuitionService tuitionService = new TuitionServiceImpl();
        Student student = new Student("S01", "Alice", "BSIT", 2);
        student.setScholarshipDiscountPercent(50.0);

        double total = tuitionService.calculateFee(
                student,
                List.of(new Course("CC101", "Intro to Computing", 3))
        );

        assertEquals(2250.0, total);
    }
}
