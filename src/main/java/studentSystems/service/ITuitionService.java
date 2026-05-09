package studentSystems.service;

import studentSystems.exception.InvalidPaymentAmountException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.model.Course;
import studentSystems.model.Student;

import java.util.List;

public interface ITuitionService {
    double calculateFee(Student student, List<Course> courses);
    void makePayment(String studentId, double amount) throws RecordNotFoundException, InvalidPaymentAmountException;
    double getRemainingBalance(String studentId) throws RecordNotFoundException;
    String getPaymentStatus(String studentId) throws RecordNotFoundException;
}
