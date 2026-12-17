package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Course Class Tests")
public class CourseTest {

    private Course course;

    @BeforeEach
    public void setUp()
    {
        course = new Course("CS101", "Introduction to Computer Science", 3);
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString()
    {
        String result = course.toString();
        assertTrue(result.contains("CS101"));
        assertTrue(result.contains("Introduction to Computer Science"));
        assertTrue(result.contains("3"));
    }

    @Test
    @DisplayName("Should give correct equality")
    public void testEquals()
    {
        var obj = course;
        assertTrue(course.equals(obj));
        assertFalse(course.equals(null));
        
        var course1 = new Course(course.getCourseId(), course.getName(), course.getCredits());
        assertTrue(course.equals(course1));
    }
}
