package studentSystems;

import org.junit.jupiter.api.Test;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.model.Instructor;
import studentSystems.service.IInstructorService;
import studentSystems.service.impl.InstructorServiceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InstructorServiceTest {

    @Test
    void testUpdateInstructor_UpdatesDetails() throws Exception {
        IInstructorService instructorService = new InstructorServiceImpl();
        instructorService.addInstructor(new Instructor("I01", "Prof. Santos", "Programming"));

        instructorService.updateInstructor(new Instructor("I01", "Prof. Santos Jr.", "Data Structures"));

        Instructor updated = instructorService.findInstructor("I01");
        assertEquals("Prof. Santos Jr.", updated.getFullName());
        assertEquals("Data Structures", updated.getSpecialization());
    }

    @Test
    void testRemoveInstructor_RemovesRecord() throws Exception {
        IInstructorService instructorService = new InstructorServiceImpl();
        instructorService.addInstructor(new Instructor("I01", "Prof. Santos", "Programming"));

        instructorService.removeInstructor("I01");

        assertEquals(0, instructorService.getAllInstructors().size());
    }

    @Test
    void testRemoveInstructor_MissingInstructorThrowsException() {
        IInstructorService instructorService = new InstructorServiceImpl();
        assertThrows(RecordNotFoundException.class, () -> instructorService.removeInstructor("I99"));
    }
}
