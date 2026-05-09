package studentSystems.service;

import studentSystems.exception.DuplicateRecordException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.model.Student;

import java.util.List;

public interface IStudentService {
    void addStudent(Student student) throws DuplicateRecordException;
    void updateStudent(Student student) throws RecordNotFoundException;
    void removeStudent(String studentId) throws RecordNotFoundException;
    List<Student> getAllStudents();
    Student findStudent(String studentId);
}
