package com.bootcamp.onlineschool.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.*;

import com.bootcamp.onlineschool.Exceptions.*;
import com.fasterxml.jackson.databind.ObjectMapper;

@IndicativeSentencesGeneration(
    separator = IndicativeSentencesGeneration.DEFAULT_SEPARATOR, 
    generator = DisplayNameGenerator.Simple.class
)
@DisplayName("Teacher Class Tests")
public class TeacherTest {

    static final String NO_BEFORE_EACH_TAG = "no-outer-before-each";
    Teacher teacher;

    @BeforeEach
    void setUp(TestInfo testInfo)
    {
        if(testInfo.getTags().contains(NO_BEFORE_EACH_TAG))
            return;

        teacher = new Teacher(Teacher.JOHN);
    }

    @Nested
    @Tag(NO_BEFORE_EACH_TAG)
    class ConstructorTests
    {
        @Test
        @DisplayName("Should create a new Teacher via four-argument constructor correctly")
        void testCreateWithFourArguments() {
            assertDoesNotThrow(() -> teacher = new Teacher("TCH001", "John Doe", "john.doe@example.com", "Math"));
            assertNotNull(teacher.getCoursesTaught());
            assertEquals(0, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should create a new Teacher via full-argument constructor correctly")
        void testCreateWithFullArguments() {

            assertDoesNotThrow(() -> teacher = new Teacher("TCH001", "John Doe", "john.doe@example.com", "Math"
            , 5, null));

            assertEquals(0, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should not create a new Teacher with invalid email")
        void testCreateWithInvalidEmail() {
            assertThrows(IllegalArgumentException.class, () -> new Teacher("TCH001", "John Doe", null, "Math"));
            assertThrows(IllegalArgumentException.class, () -> new Teacher("TCH001", "John Doe", "invalid-email", "Math"));
        }

        @Test
        @DisplayName("Should not create a new Teacher with negative years of experience")
        void testCreateWithNegativeExperience() {
            assertThrows(IllegalArgumentException.class, () -> new Teacher("TCH001", "John Doe", "john.doe@example.com", "Math", -1, null));
        }

        @Test
        @DisplayName("Should copy the supplied course list")
        void testCopySuppliedCourseList() {
            var courses = new java.util.ArrayList<>(List.of(Course.MATH, Course.PHYSICS));
            teacher = new Teacher("TCH001", "John Doe", "john.doe@example.com", "Math", 5, courses);

            courses.clear();

            assertEquals(2, teacher.getCourseCount());
            assertEquals(List.of(Course.MATH, Course.PHYSICS), teacher.getCoursesTaught());
        }

        @Test
        @DisplayName("Prototype constructor should work correctly")
        void testPrototypeConstructor() {
            teacher = new Teacher(Teacher.JOHN);
            var john = Teacher.JOHN;
            assertEquals(john.getId(), teacher.getId());
            assertEquals(john.getName(), teacher.getName());
            assertEquals(john.getEmail(), teacher.getEmail());
            assertEquals(john.getDepartment(), teacher.getDepartment());
            assertEquals(john.getYearsOfExperience(), teacher.getYearsOfExperience());
        }
    }

    @Nested
    class CourseManagementTests
    {
        @Test
        @DisplayName("Should add a course to the teacher's list of courses taught")
        void testAddCourse() {
            
            assertDoesNotThrow(() -> teacher.addCourse(Course.MATH));
            assertEquals(1, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should not add a null course to the teacher's list of courses taught")
        void testAddNullCourse() {
            assertThrows(IllegalArgumentException.class, () -> teacher.addCourse(null));
        }

        @Test 
        @DisplayName("Should not add an already assigned course to the teacher's list of courses taught")
        void testAddAlreadyAssignedCourse() {
            assertDoesNotThrow(() -> teacher.addCourse(Course.MATH));
            assertThrows(AlreadyAssignedException.class, () -> teacher.addCourse(Course.MATH));
        }

        @Test
        @DisplayName("Should remove a course from the teacher's list of courses taught")
        void testRemoveCourse() {
            assertDoesNotThrow(() -> teacher.addCourse(Course.MATH));
            assertDoesNotThrow(() -> teacher.removeCourse(Course.MATH));
            assertEquals(0, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should throw NotAssignedException when removing a course that is not assigned to the teacher")
        void testRemovingUnassignedCourse() {
            assertThrows(NotAssignedException.class, () -> teacher.removeCourse(Course.MATH));
        }

        @Test
        @DisplayName("Should throw exception when removing null course")
        void testRemovingNullCourse() {
            assertThrows(IllegalArgumentException.class, () -> teacher.removeCourse(null));
        }

    }

    @Nested
    class ExperiencedTests
    {
        @Test
        @DisplayName("Should return false when experience is less than 5")
        void testIsExperiencedFalseReturn() {
            assertFalse(Teacher.isExperienced(4));
        }

        @Test
        @DisplayName("Should return true when experience is 5 or more")
        void testIsExperiencedTrueReturn() {
            assertTrue(Teacher.isExperienced(5));
            assertTrue(Teacher.isExperienced(10));
        }

        @Test
        @DisplayName("Should throw exception when passing null teacher")
        void testIsExperiencedNullTeacher() {
            assertThrows(IllegalArgumentException.class, () -> Teacher.isExperienced(null));
        }

        @Test
        @DisplayName("Should throw exception when passing negative years of experience")
        void testIsExperiencedNegativeExperience() {
            assertThrows(IllegalArgumentException.class, () -> Teacher.isExperienced(-1));
        }

        @Test
        @DisplayName("Should work correctly with a teacher instance")
        void testIsExperiencedWithTeacher() {
            assertTrue(teacher.isExperienced());
        }
    }

    @Nested
    class ValidationTests
    {

        @Test 
        @DisplayName("Should set the teacher's years of experience correctly")
        void testSetYearsOfExperience() {
            assertDoesNotThrow(() -> teacher.setYearsOfExperience(8));
            assertEquals(8, teacher.getYearsOfExperience());
        }

        @Test
        @DisplayName("Should throw exception when setting negative years of experience")
        void testSetNegativeYearsOfExperience() {
            assertThrows(IllegalArgumentException.class, () -> teacher.setYearsOfExperience(-1));
        }

        @Test
        @DisplayName("Should set the teacher's email correctly")
        void testSetEmail() {
            assertDoesNotThrow(() -> teacher.setEmail("john.doe@school.edu"));
            assertEquals("john.doe@school.edu", teacher.getEmail());
        }

        @Test
        @DisplayName("Should throw exception when passing null to setEmail")
        void testSetNullEmail() {
            assertThrows(IllegalArgumentException.class, () -> teacher.setEmail(null));
        }

        @Test
        @DisplayName("Should throw exception when passing invalid email format to setEmail")
        void testSetInvalidEmail() {
            assertThrows(IllegalArgumentException.class, () -> teacher.setEmail("invalid-email"));
        }
    }

    @Test
    @DisplayName("Equals should return true for two teachers with the same ID")
    void testEqualsSameId() {
        Teacher teacher2 = new Teacher(teacher);
        assertTrue(teacher.equals(teacher2));
    }

    @Test
    @DisplayName("Equals should return false for two teachers with different IDs")
    void testEqualsDifferentId() {
        Teacher teacher2 = Teacher.JANE;
        assertFalse(teacher.equals(teacher2));
    }

    @Test
    @DisplayName("HashCode should be consistent for the same teacher")
    void testHashCodeConsistency() {
        Teacher teacher2 = new Teacher(Teacher.JOHN);
        assertEquals(teacher.hashCode(), teacher2.hashCode());
    }

    @Test
    @DisplayName("HashCode should be different for teachers with different IDs")
    void testHashCodeDifferentId() {
        Teacher teacher2 = new Teacher("TCH002", "John Doe", "john.doe@example.com", "Math", 5, null);
        assertNotEquals(teacher.hashCode(), teacher2.hashCode());
    }

    @Test
    @DisplayName("ToString should return a Json representation of the teacher")
    void testToString() {
        var mapper = new ObjectMapper();
            String expected = assertDoesNotThrow(() -> mapper.writeValueAsString(teacher));

        assertEquals(expected, teacher.toString());
    }
}
