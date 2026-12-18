package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("User Class Tests")
public class UserTest {

    private Student student;
    private Teacher teacher;

    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", 20, "john.doe@school.edu");
        teacher = new Teacher("TEA001", "Jane Smith", "jane.smith@school.edu", "Mathematics");
    }

    @Test
    @DisplayName("Should upcast to user class correctly")
    public void testUpcasting() {
        User userStudent = student;
        User userTeacher = teacher;

        assertEquals("Student", userStudent.getRole());
        assertEquals("Teacher", userTeacher.getRole());
    }

    @Test
    @DisplayName("Should show correct inheritance behavior")
    public void testInheritanceBehavior()
    {
        User userStudent = student;
        User userTeacher = teacher;

        assertEquals("STU001", student.getId());
        assertEquals("Jane Smith", teacher.getName());
        assertTrue(userStudent instanceof Student);
        assertTrue(userTeacher instanceof Teacher);
    }
}
