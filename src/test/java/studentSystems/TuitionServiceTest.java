package studentSystems;

import org.junit.jupiter.api.Test;
import studentSystems.exception.InvalidPaymentAmountException;
import studentSystems.model.Course;
import studentSystems.model.Student;
import studentSystems.service.ITuitionService;
import studentSystems.service.impl.TuitionServiceImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TuitionServiceTest {

    @Test
    void testCalculateFee_ReturnsCorrectAmount() {
        ITuitionService tuitionService = new TuitionServiceImpl();
        Student student = new Student("S01", "Alice", "BSIT", 1);
        List<Course> courses = List.of(
                new Course("CC101", "Intro to Computing", 3),
                new Course("CC102", "Programming 1", 4)
        );

        double total = tuitionService.calculateFee(student, courses);
        assertEquals(10500.0, total);
    }

    @Test
    void testMakePayment_UpdatesRemainingBalance() throws Exception {
        ITuitionService tuitionService = new TuitionServiceImpl();
        Student student = new Student("S01", "Alice", "BSIT", 1);
        tuitionService.calculateFee(student, List.of(new Course("CC101", "Intro to Computing", 3)));

        tuitionService.makePayment("S01", 2000.0);

        assertEquals(2500.0, tuitionService.getRemainingBalance("S01"));
    }

    @Test
    void testMakePayment_OverpaymentThrowsException() throws Exception {
        ITuitionService tuitionService = new TuitionServiceImpl();
        Student student = new Student("S01", "Alice", "BSIT", 1);
        tuitionService.calculateFee(student, List.of(new Course("CC101", "Intro to Computing", 3)));

        assertThrows(InvalidPaymentAmountException.class, () -> tuitionService.makePayment("S01", 6000.0));
    }
}
