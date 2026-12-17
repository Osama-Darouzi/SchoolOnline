package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.bootcamp.onlineschool.Exceptions.*;

import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    private Course course1, course2, course3;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe",16 , "john@school.edu");
        course1 = new Course("CS101", "Introduction to Computer Science", 3);
        course2 = new Course("MATH201", "Calculus I", 5);
        course3 = new Course("ENG301", "English Literature", 2);
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should validate age correctly")
    public void testAgeValidation() 
    {
        assertDoesNotThrow(() -> student.setAge(16));
        assertDoesNotThrow(() -> student.setAge(50));
        assertDoesNotThrow(() -> student.setAge(100));

        assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));
    }
    
    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());
        
        Student invalidStudent = new Student("STU002", "Jane Doe", 16, "invalid-email");
        assertFalse(invalidStudent.isValidEmail());
    }
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }

    @Test
    @DisplayName("Should enroll courses correctly")
    public void testEnrollCourse() throws EnrollmentException 
    {
        student.enrollInCourse(course1);
        assertTrue(student.getEnrolledCourses().contains(course1));

        // Enrolling in the same course again should throw exception
        assertThrows(EnrollmentException.class, () -> student.enrollInCourse(course1)); 
        assertThrows(IllegalArgumentException.class, () -> student.enrollInCourse(null));
    }

    @Test
    @DisplayName("Should drop courses correctly")
    public void testDroppingCourse() throws EnrollmentException, NotEnrolledException
    {
        student.enrollInCourse(course1);
        student.dropCourse(course1);

        assertFalse(student.getEnrolledCourses().contains(course1));

        // Dropping a course not enrolled in should throw exception
        assertThrows(NotEnrolledException.class, () -> student.dropCourse(course2)); 
        assertThrows(IllegalArgumentException.class, () -> student.dropCourse(null));
    }

    @Test
    @DisplayName("Should calculate total credits correctly")
    public void testTotalCredits() throws EnrollmentException
    {
        student.enrollInCourse(course1);
        student.enrollInCourse(course2);
        student.enrollInCourse(course3);

        assertEquals(10, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.8"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", 17, "different@school.edu");
        Student student3 = new Student("STU002", "John Doe", 16, "john@school.edu");
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }
}
