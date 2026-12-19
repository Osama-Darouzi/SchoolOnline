package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.Comparators.StudentEmailDomainComparator;
import com.bootcamp.onlineschool.Comparators.StudentGpaNameComparator;
import com.bootcamp.onlineschool.Comparators.StudentNameComparator;
import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for StudentRegistry class
 * Demonstrates:
 * - Testing collections
 * - Testing search and filter operations
 * - Testing sorting
 * - Testing edge cases
 */
@DisplayName("StudentRegistry Class Tests")
public class StudentRegistryTest {
    
    private StudentRegistry registry;
    private Student student1;
    private Student student2;
    private Student student3;
    
    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        student1 = new Student("STU001", "Alice Johnson",23 , "alice@school.edu", 3.8);
        student2 = new Student("STU002", "Bob Smith",30 ,"bob@school.edu", 3.5);
        student3 = new Student("STU003", "Charlie Brown",35 ,"charlie@school.edu", 3.9);
    }
    
    @Test
    @DisplayName("Should add students to registry")
    public void testAddStudent() {
        registry.addStudent(student1);
        assertEquals(1, registry.count());
        
        registry.addStudent(student2);
        assertEquals(2, registry.count());
    }
    
    @Test
    @DisplayName("Should throw exception when adding null student")
    public void testAddNullStudent() {
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(null));
    }
    
    @Test
    @DisplayName("Should throw exception when adding student with invalid email")
    public void testAddStudentWithInvalidEmail() {
        Student invalidStudent = new Student("STU004", "Invalid", 16, "invalid-email");
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(invalidStudent));
    }
    @Test
    @DisplayName("Email domain validation")
    public void testEmailDomainValidation()
    {
        assertTrue(Student.isValidEmail("student@school.edu"));
        assertTrue(Student.isValidEmail("john.doe@school.edu"));

        assertFalse(Student.isValidEmail("student@gmail.com"));
        assertFalse(Student.isValidEmail("student@school.com"));
    }
    
    @Test
    @DisplayName("Should find student by ID")
    public void testFindStudentById() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        
        Student found = registry.findStudentById("STU001");
        assertNotNull(found);
        assertEquals("Alice Johnson", found.getName());
        
        Student notFound = registry.findStudentById("STU999");
        assertNull(notFound);
    }
    
    @Test
    @DisplayName("Should find students by name")
    public void testFindStudentsByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> results = registry.findStudentsByName("Charlie");
        assertEquals(1, results.size());
        assertEquals("Charlie Brown", results.get(0).getName());
        
        List<Student> allResults = registry.findStudentsByName("a");
        assertEquals(2, allResults.size()); // Alice and Charlie
    }

    @Test
    @DisplayName("Shhould find email with case-insensitivity")
    public void testFindStudentByEmail()
    {
        registry.addStudents(student1, student2, student3);

        assertNotNull(registry.findStudentByEmail("alice@school.edu"));
        assertNotNull(registry.findStudentByEmail("ALICE@school.edu"));
        assertNull(registry.findStudentByEmail("john.doe@school.edu"));
        assertNull(registry.findStudentByEmail(null));
        assertNull(registry.findStudentByEmail(""));
    }

    @Test
    @DisplayName("Should find students by GPA in range correctly")
    public void testFindStudentsByGpaRange()
    {
        registry.addStudents(student1, student2, student3);

        // Inclusive range test
        var results = registry.findStudentsByGpaRange(3.5, 3.8);
        assertEquals(2, results.size());
        assertEquals("Alice Johnson", results.get(0).getName());
        assertEquals("Bob Smith", results.get(1).getName());

        // All students in range
        results = registry.findStudentsByGpaRange(1, 4);
        assertEquals(3, results.size());

        // No students in range
        results = registry.findStudentsByGpaRange(0, 1);
        assertEquals(0, results.size());

        // Invalid range test
        assertThrows(IllegalArgumentException.class, () -> registry.findStudentsByGpaRange(3.8, 3.5));
        assertThrows(IllegalArgumentException.class, () -> registry.findStudentsByGpaRange(-1.0, 3.0));
        assertThrows(IllegalArgumentException.class, () -> registry.findStudentsByGpaRange(3.0, 5.0));
    }

    @Test
    @DisplayName("Should find students by email domain")
    public void testFindStudentsByEmailDomain() 
    {
        registry.addStudents(student1, student2, student3);

        List<Student> results = registry.findStudentsByEmailDomain("school.edu");
        assertEquals(3, results.size());

        results = registry.findStudentsByEmailDomain("School.Edu");
        assertEquals(0, results.size());

        // Invalid domain tests
        assertThrows(IllegalArgumentException.class, () -> registry.findStudentsByEmailDomain(null));
        assertThrows(IllegalArgumentException.class, () -> registry.findStudentsByEmailDomain(""));

        // Empty Registry test
        registry.clear();
        results = registry.findStudentsByEmailDomain("school.edu");
        assertEquals(0, results.size());
    }

    @Test
    @DisplayName("Should remove student from registry")
    public void testRemoveStudent() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.count());
        
        boolean removed = registry.removeStudent("STU001");
        assertTrue(removed);
        assertEquals(1, registry.count());
        
        boolean notRemoved = registry.removeStudent("STU999");
        assertFalse(notRemoved);
    }
    
    @Test
    @DisplayName("Should sort students by name")
    public void testSortByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByName();
        assertEquals(3, sorted.size());
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Bob Smith", sorted.get(1).getName());
        assertEquals("Charlie Brown", sorted.get(2).getName());
    }
    
    @Test
    @DisplayName("Should sort students by GPA descending")
    public void testSortByGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByGpa();
        assertEquals(3, sorted.size());
        assertEquals(3.9, sorted.get(0).getGpa());
        assertEquals(3.8, sorted.get(1).getGpa());
        assertEquals(3.5, sorted.get(2).getGpa());
    }
    
    @Test
    @DisplayName("Should filter students by GPA threshold")
    public void testGetStudentsWithHighGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> highGpa = registry.getStudentsWithHighGpa(3.7);
        assertEquals(2, highGpa.size());
        
        List<Student> veryHighGpa = registry.getStudentsWithHighGpa(3.9);
        assertEquals(1, veryHighGpa.size());
    }

    @Test
    @DisplayName("Should sort with custome comparator correctly")
    public void testCustomComparator()
    {
        registry.addStudents(student1, student2, student3);

        var sorted = registry.getAllStudentsSorted(new StudentNameComparator());

        assertEquals(List.of("Alice Johnson", "Bob Smith", "Charlie Brown"),
                     sorted.stream().map(Student::getName).toList());

        sorted = registry.getAllStudentsSorted(new StudentGpaNameComparator());

        assertEquals(List.of("STU003", "STU001", "STU002"), sorted.stream().map(Student::getId).toList());

        registry.findStudentByEmail("charlie@school.edu").setEmail("charlie@aschool.edu");
        sorted = registry.getAllStudentsSorted(new StudentEmailDomainComparator());

        assertEquals(List.of("STU003", "STU001", "STU002")
                    , sorted.stream().map(Student::getId).toList());

    }

    @Test
    @DisplayName("Should handle edge cases")
    public void testCustomSortEdgeCases() {
        assertTrue(registry.getAllStudentsSorted(new StudentNameComparator()).isEmpty());

        registry.addStudent(student1);
        assertEquals(
                List.of(student1),
                registry.getAllStudentsSorted(new StudentNameComparator())
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> registry.getAllStudentsSorted(null)
        );
    }

    @Test
    @DisplayName("Should sort students using custom gpa then name comparator")
    public void testGpaThenNameComparator()
    {
        Student zoe = new Student("STU004", "Zoe", 20, "zoe@school.edu", 3.8);
        Student alex = new Student("STU005", "Alex", 20, "alex@school.edu", 3.8);
        Student mina = new Student("STU006", "Mina", 20, "mina@school.edu", 3.9);

        registry.addStudents(zoe, alex, mina);

        var sorted = registry.getAllStudentsSorted(new StudentGpaNameComparator());

        assertEquals(List.of("Mina", "Alex", "Zoe"), sorted.stream().map(Student::getName).toList());
    }

    @Test
    @DisplayName("Should get GPA distribution correctly")
    public void testGetGpaDistribution()
    {
        student1.setGpa(4.0);
        student2.setGpa(3.69);
        student3.setGpa(2.69);
        registry.addStudents(student1, student2, student3);
        registry.addStudent(new Student("STU004", "Zoe", 20, "zoe@school.edu", 1.69));
        registry.addStudent(new Student("STU005", "Alex", 20, "alex@school.edu", .99));
        
        registry.addStudent(new Student("STU006", "Mina", 20, "mina@school.edu", 3.7));
        registry.addStudent(new Student("STU007", "John", 20, "john@school.edu", 2.7));
        registry.addStudent(new Student("STU008", "Mark", 20, "mark@school.edu", 1.7));
        registry.addStudent(new Student("STU009", "Sarah", 20, "sarah@school.edu", 1));
        registry.addStudent(new Student("STU010", "Ahmad", 20, "ahmad@school.edu", 0));
        
        var map = registry.getGpaDistribution();
        map.entrySet().forEach(entry -> assertEquals(2, entry.getValue()));


        registry.clear();
        map = registry.getGpaDistribution();
        map.entrySet().forEach(entry -> assertEquals(0, entry.getValue()));

        registry.addStudent(student1);
        map = registry.getGpaDistribution();
        map.entrySet().forEach(entry -> {
            if(!entry.getKey().equals("A"))
                assertEquals(0, entry.getValue());
            else
                assertEquals(1, entry.getValue());
        });
    }

    @Test
    @DisplayName("Should get top N students by GPA correctly")
    public void testGetTopStudents()
    {   
        student1.setGpa(4.0);
        student2.setGpa(3.5);
        student3.setGpa(3.5);
        registry.addStudents(student1, student2, student3);
        registry.addStudent(new Student("STU004", "Zoe", 20, "zoe@school.edu", 3.5));
        registry.addStudent(new Student("STU005", "Alex", 20, "alex@school.edu", 3.5));
        
        registry.addStudent(new Student("STU006", "Mina", 20, "mina@school.edu", 3.5));
        registry.addStudent(new Student("STU007", "John", 20, "john@school.edu", 2.7));
        registry.addStudent(new Student("STU008", "Mark", 20, "mark@school.edu", 1.7));
        registry.addStudent(new Student("STU009", "Sarah", 20, "sarah@school.edu", 1));
        registry.addStudent(new Student("STU010", "Ahmad", 20, "ahmad@school.edu", 0));

        var top3 = registry.getTopStudents(3);
        assertEquals(3, top3.size());
        assertEquals(4.0, top3.get(0).getGpa());
        assertEquals(3.5, top3.get(1).getGpa());
        assertEquals(3.5, top3.get(2).getGpa());

        var all = registry.getTopStudents(11);
        assertEquals(10, all.size());

        assertThrows(IllegalArgumentException.class, () -> registry.getTopStudents(0));
        assertThrows(IllegalArgumentException.class, () -> registry.getTopStudents(-1));
    }

    @Test
    @DisplayName("Should get students with GPA percentile correctly")
    public void testGetStudentsWithGpaPercentile()
    {
        assertEquals(0, registry.getStudentsByGpaPercentile(50).size());

        student1.setGpa(3.5);
        student2.setGpa(3.0);
        student3.setGpa(2.0);
        registry.addStudents(student1, student2, student3);
        registry.addStudent(new Student("STU004", "Zoe", 20, "zoe@school.edu", 1.5));
        registry.addStudent(new Student("STU005", "Alex", 20, "alex@school.edu", 1));

        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(-1));
        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(150)); 

        assertEquals(1, registry.getStudentsByGpaPercentile(100).size());
        assertEquals(3, registry.getStudentsByGpaPercentile(50).size());
        assertEquals(5, registry.getStudentsByGpaPercentile(0).size());
    }
    
    @Test
    @DisplayName("Should calculate average GPA")
    public void testGetAverageGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        double average = registry.getAverageGpa();
        assertEquals((3.8 + 3.5 + 3.9) / 3, average, 0.01);
    }
    
    @Test
    @DisplayName("Should return 0 average GPA for empty registry")
    public void testGetAverageGpaEmpty() {
        assertEquals(0.0, registry.getAverageGpa());
    }
    
    @Test
    @DisplayName("Should clear all students")
    public void testClear() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.count());
        
        registry.clear();
        assertEquals(0, registry.count());
    }
}
