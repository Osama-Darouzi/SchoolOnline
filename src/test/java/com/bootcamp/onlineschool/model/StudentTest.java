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
        assertEquals("STU001", student.getId());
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
    public void testEnrollCourse() throws AlreadyAssignedException 
    {
        student.enrollInCourse(course1);
        assertTrue(student.isEnrolledIn(course1));

        // Enrolling in the same course again should throw exception
        assertThrows(AlreadyAssignedException.class, () -> student.enrollInCourse(course1)); 
        assertThrows(IllegalArgumentException.class, () -> student.enrollInCourse(null));
    }

    @Test
    @DisplayName("Should drop courses correctly")
    public void testDroppingCourse() throws AlreadyAssignedException, NotAssignedException
    {
        student.enrollInCourse(course1);
        student.dropCourse(course1);

        assertFalse(student.isEnrolledIn(course1));

        // Dropping a course not enrolled in should throw exception
        assertThrows(NotAssignedException.class, () -> student.dropCourse(course2)); 
        assertThrows(IllegalArgumentException.class, () -> student.dropCourse(null));
    }

    @Test
    @DisplayName("Should calculate total credits correctly")  
    public void testTotalCredits() throws AlreadyAssignedException
    {
        student.enrollInCourse(course1);
        student.enrollInCourse(course2);
        student.enrollInCourse(course3);

        assertEquals(10, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should assign grades correctly")
    public void testAssignGrade() throws AlreadyAssignedException, NotAssignedException
    {
        student.enrollInCourse(course1);
        assertDoesNotThrow(() -> student.setGrade(course1, "A"));
        assertEquals("A", student.getGrade(course1));

        //invalid grade assignment should throw exception
        student.enrollInCourse(course2);
        assertThrows(InvalidGradeException.class, () -> student.setGrade(course2, "G")); 
        assertThrows(InvalidGradeException.class, () -> student.setGrade(course2, "E"));
        assertThrows(InvalidGradeException.class, () -> student.setGrade(course2, "AB"));
        assertDoesNotThrow(() -> student.setGrade(course2, null));
        
        assertThrows(InvalidGradeException.class, () -> Student.mapGrade(null));

        // Assigning grade to a course not enrolled in should throw exception
        assertThrows(NotAssignedException.class, () -> student.setGrade(course3, "B")); 
        
        assertThrows(IllegalArgumentException.class, () -> student.setGrade(null, "A"));
    }

    @Test
    @DisplayName("Should Handle null map correctly")
    public void testCalculateGpaNullMap()
    {
        assertThrows(IllegalArgumentException.class, () -> Student.calculateGpa(null));
    }

    @Test
    @DisplayName("Should calculate GPA for mixed grades correctly")
    public void testCalculateGpaMixed() throws AlreadyAssignedException, NotAssignedException, InvalidGradeException
    {
        student.enrollInCourse(course1);
        student.enrollInCourse(course2);
        student.enrollInCourse(course3);

        student.setGrade(course1, "A");
        student.setGrade(course2, "B");
        student.setGrade(course3, "C");

        double expectedGpa = (4.0 * course1.getCredits() + 3.0 * course2.getCredits() + 2.0 * course3.getCredits()) / student.getTotalCredits(); // Average of A, B, C
        assertEquals(expectedGpa, Student.calculateGpa(student.getEnrolledCourses()));
    }

    @Test
    @DisplayName("Should calculate GPA for Perfect grades correctly")
    public void testCalculateGpaPerfect() throws AlreadyAssignedException, NotAssignedException, InvalidGradeException
    {
        student.enrollInCourse(course1);
        student.enrollInCourse(course2);
        student.enrollInCourse(course3);

        student.setGrade(course1, "A");
        student.setGrade(course2, "A");
        student.setGrade(course3, "A");

        double expectedGpa = 4.0; 
        assertEquals(expectedGpa, Student.calculateGpa(student.getEnrolledCourses()));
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
