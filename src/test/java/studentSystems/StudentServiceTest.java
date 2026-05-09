package studentSystems;

import org.junit.jupiter.api.Test;
import studentSystems.exception.DuplicateRecordException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.model.Student;
import studentSystems.service.IStudentService;
import studentSystems.service.impl.StudentServiceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StudentServiceTest {

    @Test
    void testAddStudent_DuplicateIdThrowsException() throws Exception {
        IStudentService studentService = new StudentServiceImpl();
        studentService.addStudent(new Student("S01", "Alice", "BSIT", 1));

        assertThrows(DuplicateRecordException.class,
                () -> studentService.addStudent(new Student("S01", "Alicia", "BSCS", 1)));
    }

    @Test
    void testUpdateStudent_MissingStudentThrowsException() {
        IStudentService studentService = new StudentServiceImpl();

        assertThrows(RecordNotFoundException.class,
                () -> studentService.updateStudent(new Student("S99", "Ghost", "BSIT", 4)));
    }

    @Test
    void testRemoveStudent_RemovesRecord() throws Exception {
        IStudentService studentService = new StudentServiceImpl();
        studentService.addStudent(new Student("S01", "Alice", "BSIT", 1));

        studentService.removeStudent("S01");

        assertEquals(0, studentService.getAllStudents().size());
    }
}
