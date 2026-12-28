package com.bootcamp.onlineschool;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import com.bootcamp.onlineschool.model.Student;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.IndicativeSentencesGeneration;
import org.junit.jupiter.api.Nested;

@IndicativeSentencesGeneration(
    separator = " -> ", 
    generator = org.junit.jupiter.api.DisplayNameGenerator.ReplaceUnderscores.class
)
public class StudentRegistryParameterizedTest {

    StudentRegistry registry ;
    Student student;

    @BeforeEach
    void setUp() {
        registry = new StudentRegistry();
        student = new Student(Student.ALICE);
    }

    @Nested
    class Email_Validation_Tests
    {
        @ParameterizedTest
        @DisplayName("Should accept adding student with valid email formats")
        @ValueSource(strings = {
            "john.doe@example.com",
            "jane.smith@example.com",
            "bob.johnson@example.com", 
            "ahmed.ali@example.com",
            "sara.mohamed@example.com", 
            "mark.williams@school.edu", 
            "mary.harris@school.edu",
            "mohammed.ali@school.edu",
            "besher.ahmed@school.edu",
            "fatima.khan@school.edu"
        })
        void testValidEmail(String email) {
            student.setEmail(email);
            assertDoesNotThrow(() -> registry.addStudent(student));
        }

        @ParameterizedTest
        @DisplayName("Should reject adding student with invalid email formats")
        @NullSource
        @ValueSource(strings = {
            "plaintext",
            "missingatsign.com",
            "missingdomain@",
            "missingdot@domain",
            "invalid_dot@domain,com",
            "invalid_at#domain.com",
            "",
            "   ",
            ".",
            "@"
        })
        void testInvalidEmail(String email) {
            student.setEmail(email);
            assertThrows(IllegalArgumentException.class, () -> registry.addStudent(student));
        }
    }

    @Nested
    class Gpa_Boundary_Tests
    {
        @ParameterizedTest
        @DisplayName("Should accept valid GPA values")
        @CsvSource({
            "STU001, Alice Smith, alice.smith@example.com, 0.0",
            "STU002, Bob Johnson, bob.johnson@example.com, 1.5",
            "STU003, Charlie Brown, charlie.brown@example.com, 2.0",
            "STU004, Besher Ahmed, besher.ahmed@example.com, 2.5",
            "STU005, Fatima Khan, fatima.khan@example.com, 3.0",
            "STU006, Mohammed Ali, mohammed.ali@example.com, 3.5",
            "STU007, Ahmed Hassan, ahmed.hassan@example.com, 4.0"
        })
        void testValidGpa(String id, String name, String email, double gpa) {
            assertDoesNotThrow(() -> student = new Student(id, name, email, gpa));
            assertEquals(gpa, student.getGpa());
        }

        @ParameterizedTest
        @DisplayName("Should reject invalid GPA values")
        @ValueSource(doubles = {-1.0, -0.1, 4.1, 5.0})
        void testInvalidGpa(double gpa) {
            assertThrows(IllegalArgumentException.class, () -> student.setGpa(gpa));
        }
    }

    @ParameterizedTest
    @MethodSource("studentProvider")
    @DisplayName("Should add multiple students to the registry successfully")
    void testBulkStudentAddition(Stream<Student> students) {
        var studentList = students.toList();
        for (Student s : studentList) {
            assertDoesNotThrow(() -> registry.addStudent(s));
        }
        assertEquals(studentList.size(), registry.getAllStudentsSortedByName().size());

        for (Student s : studentList) {
            assertNotNull(registry.findStudentById(s.getId()));
        }
    }

    static Stream<Stream<Student>> studentProvider() 
    {
        return Stream.of(Stream.of(
            Student.ALICE,
            Student.BOB,
            Student.CHARLIE,
            Student.BESHER,
            Student.FATIMA,
            Student.MOHAMMED,
            Student.AHMED,
            Student.SARA,
            Student.MARK,
            Student.MARY,
            Student.JOHN,
            Student.JANE,
            Student.EMILY,
            Student.DAVID,
            Student.LISA
        ));
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-students.csv", numLinesToSkip = 1)
    @DisplayName("Should add students from CSV file successfully")
    void testAddStudentsFromCsvFile(String id, String name, String email, double gpa) {
        Student studentFromCsv = new Student(id, name, email, gpa);
        assertDoesNotThrow(() -> registry.addStudent(studentFromCsv));
        assertNotNull(registry.findStudentById(id));
    }

}

