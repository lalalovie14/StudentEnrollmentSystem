# Interface-Driven Enrollment System

A Java console application demonstrating advanced Object-Oriented Programming through a fully interface-driven architecture for managing student enrollments, instructors, courses, and tuition fees.

## Features

### Core (Phase 1 & 2)
- **Strict Interface Architecture** — All business logic is declared in interfaces (`IStudentService`, `IInstructorService`, `ICourseService`, `ITuitionService`, `IEnrollmentService`) and implemented in separate `*Impl` classes.
- **Full CRUD** for Students, Instructors, and Courses using in-memory `ArrayList` storage.
- **Institutional Hierarchy** — View Department → Sections → Instructor + enrolled Students.
- **Capacity Validation** — Enrollment is rejected with a custom `SectionFullException` when a section is full.
- **Tuition Fee Management** — Calculate fee by unit rate (₱1,500/unit), process payments, view remaining balance.

### Bonus Features
- **Custom Exceptions** — `SectionFullException`, `DuplicateRecordException`, `DuplicateEnrollmentException`, `RecordNotFoundException`, `InvalidPaymentAmountException`, `PrerequisiteNotMetException`.
- **Robust Input Validation** — Try-catch on all Scanner inputs; duplicate ID prevention.
- **Prerequisite Checking** — Students cannot enroll unless they have completed all required prerequisite courses.
- **Scholarship Discounts** — Configurable percentage discount applied to tuition calculations.
- **Unit Tests (JUnit 5)** — 10 distinct, passing tests covering enrollment, tuition, student, and instructor logic.

## Project Structure

```
src/
├── main/java/studentSystems/
│   ├── Main.java                        # CLI entry point
│   ├── exception/                       # Custom exception classes
│   ├── model/                           # Data entities (no business logic)
│   └── service/                         # Interfaces + implementations
│       └── impl/
└── test/java/studentSystems/            # JUnit 5 unit tests
```

## Running the Application

### Prerequisites
- Java 17+
- Maven 3.8+

### Run via Maven
```bash
mvn compile exec:java -Dexec.mainClass="studentSystems.Main"
```

### Run Tests
```bash
mvn test
```

## Architecture

```
UI Layer (Main.java)
       │  uses interfaces only
       ▼
Service Layer (IXxxService interfaces)
       │  implemented by
       ▼
Implementation Layer (XxxServiceImpl)
       │  operates on
       ▼
Entity Layer (model/*.java — pure data, no logic)
```

## Business Rules

- **Capacity check** — `SectionFullException` thrown when `enrolledStudents.size() >= maxCapacity`.
- **Duplicate prevention** — `DuplicateRecordException` if same ID added twice.
- **Prerequisites** — `PrerequisiteNotMetException` if student hasn't completed all required courses.
- **Tuition rate** — ₱1,500 per unit, scholarship discount applied before payment.
