package studentSystems.service.impl;

import studentSystems.exception.InvalidPaymentAmountException;
import studentSystems.exception.RecordNotFoundException;
import studentSystems.model.Course;
import studentSystems.model.Student;
import studentSystems.model.TuitionFeePayment;
import studentSystems.service.ITuitionService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TuitionServiceImpl implements ITuitionService {
    private static final double RATE_PER_UNIT = 1500.0;
    private final Map<String, TuitionFeePayment> paymentLedger = new HashMap<>();

    @Override
    public double calculateFee(Student student, List<Course> courses) {
        int totalUnits = 0;
        for (Course course : courses) {
            totalUnits += course.getUnits();
        }

        double grossFee = totalUnits * RATE_PER_UNIT;
        double discount = grossFee * (student.getScholarshipDiscountPercent() / 100.0);
        double totalFee = grossFee - discount;
        paymentLedger.put(student.getStudentId(), new TuitionFeePayment(student.getStudentId(), totalFee, 0.0));
        return totalFee;
    }

    @Override
    public void makePayment(String studentId, double amount) throws RecordNotFoundException, InvalidPaymentAmountException {
        TuitionFeePayment payment = paymentLedger.get(studentId);
        if (payment == null) {
            throw new RecordNotFoundException("No tuition record found for student: " + studentId);
        }
        if (amount <= 0) {
            throw new InvalidPaymentAmountException("Payment amount must be greater than 0.");
        }

        double remaining = payment.getTotalFee() - payment.getPaidAmount();
        if (amount > remaining) {
            throw new InvalidPaymentAmountException("Payment exceeds remaining balance.");
        }

        payment.setPaidAmount(payment.getPaidAmount() + amount);
    }

    @Override
    public double getRemainingBalance(String studentId) throws RecordNotFoundException {
        TuitionFeePayment payment = paymentLedger.get(studentId);
        if (payment == null) {
            throw new RecordNotFoundException("No tuition record found for student: " + studentId);
        }
        return payment.getTotalFee() - payment.getPaidAmount();
    }

    @Override
    public String getPaymentStatus(String studentId) throws RecordNotFoundException {
        double remaining = getRemainingBalance(studentId);
        if (remaining <= 0.0) {
            return "PAID";
        }
        return "WITH BALANCE";
    }
}
