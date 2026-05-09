package studentSystems.service.impl;

import studentSystems.exception.DuplicateRecordException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.model.Instructor;
import studentSystems.model.Section;
import studentSystems.service.IInstructorService;

import java.util.ArrayList;
import java.util.List;

public class InstructorServiceImpl implements IInstructorService {
    private final List<Instructor> instructors = new ArrayList<>();

    @Override
    public void addInstructor(Instructor instructor) throws DuplicateRecordException {
        if (findInstructor(instructor.getInstructorId()) != null) {
            throw new DuplicateRecordException("Instructor ID already exists: " + instructor.getInstructorId());
        }
        instructors.add(instructor);
    }

    @Override
    public void updateInstructor(Instructor instructor) throws RecordNotFoundException {
        Instructor existing = findInstructor(instructor.getInstructorId());
        if (existing == null) {
            throw new RecordNotFoundException("Instructor not found: " + instructor.getInstructorId());
        }
        existing.setFullName(instructor.getFullName());
        existing.setSpecialization(instructor.getSpecialization());
    }

    @Override
    public void removeInstructor(String instructorId) throws RecordNotFoundException {
        Instructor existing = findInstructor(instructorId);
        if (existing == null) {
            throw new RecordNotFoundException("Instructor not found: " + instructorId);
        }
        instructors.remove(existing);
    }

    @Override
    public void assignInstructorToSection(String instructorId, Section section) throws RecordNotFoundException {
        Instructor instructor = findInstructor(instructorId);
        if (instructor == null) {
            throw new RecordNotFoundException("Instructor not found: " + instructorId);
        }
        section.setAssignedInstructor(instructor);
    }

    @Override
    public String getInstructorDetails(String instructorId) throws RecordNotFoundException {
        Instructor instructor = findInstructor(instructorId);
        if (instructor == null) {
            throw new RecordNotFoundException("Instructor not found: " + instructorId);
        }
        return instructor.getInstructorId() + " - " + instructor.getFullName() + " (" + instructor.getSpecialization() + ")";
    }

    @Override
    public List<Instructor> getAllInstructors() {
        return new ArrayList<>(instructors);
    }

    public Instructor findInstructor(String instructorId) {
        for (Instructor instructor : instructors) {
            if (instructor.getInstructorId().equalsIgnoreCase(instructorId)) {
                return instructor;
            }
        }
        return null;
    }
}
