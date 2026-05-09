package studentSystems.service.impl;

import studentSystems.exception.DuplicateRecordException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.model.Student;
import studentSystems.service.IStudentService;

import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements IStudentService {
    private final List<Student> students = new ArrayList<>();

    @Override
    public void addStudent(Student student) throws DuplicateRecordException {
        if (findStudent(student.getStudentId()) != null) {
            throw new DuplicateRecordException("Student ID already exists: " + student.getStudentId());
        }
        students.add(student);
    }

    @Override
    public void updateStudent(Student student) throws RecordNotFoundException {
        Student existing = findStudent(student.getStudentId());
        if (existing == null) {
            throw new RecordNotFoundException("Student not found: " + student.getStudentId());
        }
        existing.setFullName(student.getFullName());
        existing.setProgram(student.getProgram());
        existing.setYearLevel(student.getYearLevel());
    }

    @Override
    public void removeStudent(String studentId) throws RecordNotFoundException {
        Student existing = findStudent(studentId);
        if (existing == null) {
            throw new RecordNotFoundException("Student not found: " + studentId);
        }
        students.remove(existing);
    }

    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student findStudent(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                return student;
            }
        }
        return null;
    }
}
