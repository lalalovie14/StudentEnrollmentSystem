package studentSystems.service;

import studentSystems.exception.DuplicateRecordException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.model.Instructor;
import studentSystems.model.Section;

import java.util.List;

public interface IInstructorService {
    void addInstructor(Instructor instructor) throws DuplicateRecordException;
    void updateInstructor(Instructor instructor) throws RecordNotFoundException;
    void removeInstructor(String instructorId) throws RecordNotFoundException;
    void assignInstructorToSection(String instructorId, Section section) throws RecordNotFoundException;
    String getInstructorDetails(String instructorId) throws RecordNotFoundException;
    List<Instructor> getAllInstructors();
    Instructor findInstructor(String instructorId);
}
