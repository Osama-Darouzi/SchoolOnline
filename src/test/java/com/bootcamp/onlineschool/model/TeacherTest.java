package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.bootcamp.onlineschool.Exceptions.*;

import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher Class Tests")
public class TeacherTest {

    private Teacher teacher;
    private Course course1;

    @BeforeEach
    public void setUp() {
        teacher = new Teacher("STU001", "John Doe", "john@school.edu", "Computer Science");
        course1 = new Course("CS101", "Introduction to Computer Science", 3);
    }

    @Test
    @DisplayName("Should assign courses correctly")
    public void testAssignCourses() {
        assertDoesNotThrow(() -> teacher.assignCourse(course1));
        assertThrows(AlreadyAssignedException.class, () -> teacher.assignCourse(course1));

        assertThrows(IllegalArgumentException.class, () -> teacher.assignCourse(null));
        
    }

    @Test
    @DisplayName("Should remove courses correctly") 
    public void testRemoveCourses() throws AlreadyAssignedException
    {
        teacher.assignCourse(course1);
        assertDoesNotThrow(() -> teacher.removeCourse(course1));
        assertThrows(NotAssignedException.class, () -> teacher.removeCourse(course1));

        assertThrows(IllegalArgumentException.class, () -> teacher.removeCourse(null));
    }
}
