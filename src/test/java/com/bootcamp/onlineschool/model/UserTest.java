package com.bootcamp.onlineschool.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@DisplayName("User Class Test")
public class UserTest {

    Student student;
    Teacher teacher;

    @BeforeEach
    public void setUp() {
        student = Student.ALICE;
        teacher = Teacher.JOHN;
    }

    @Nested
    class RolesTests
    {
        @Test
        @DisplayName("Should return Student when user is a student")
        void testGetRoleAsStudent() {
            assertEquals("Student", student.getRole());
        }

        @Test
        @DisplayName("Should return Teacher when user is a teacher")
        void testGetRoleAsTeacher() {
            assertEquals("Teacher", teacher.getRole());
        }
    }

    @Test
    @DisplayName("Different object types should not equal each other")
    void testDifferentObjectTypesNotEqual() {
        assertFalse(student.equals(teacher));
    }

    @Test
    @DisplayName("Should return false when comparing to null")
    void testCompareToNull() {
        assertFalse(student.equals(null));
    }
}
