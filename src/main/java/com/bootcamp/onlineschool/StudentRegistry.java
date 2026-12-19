package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.*;
import java.util.stream.Collectors;

/**
 * StudentRegistry class demonstrating:
 * - Collections (ArrayList, HashMap)
 * - Iteration (for-each, Iterator)
 * - Streams API
 * - Lambda expressions
 * - Sorting
 */
public class StudentRegistry {
    protected List<Student> students;
    protected Map<String, Student> studentMap;
    
    public StudentRegistry() {
        this.students = new ArrayList<>();
        this.studentMap = new HashMap<>();
    }

    public StudentRegistry(StudentRegistry other) {
        this.students = new ArrayList<>(other.students);
        this.studentMap = new HashMap<>(other.studentMap);
    }
    
    /**
     * Add a student to the registry
     */
    public void addStudent(Student student) 
    {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if(!student.isValidId())
        {
            throw new IllegalArgumentException("Invalid Student Id");
        }
        if (!student.isValidEmail()) {
            throw new IllegalArgumentException("Invalid email format");
        }

        if(findStudentById(student.getId()) != null)
            return;

        students.add(student);
        studentMap.put(student.getId(), student);
    }

    public void addStudents(Student... students) {
        for (Student student : students) {
            addStudent(student);
        }
    }
    
    /**
     * Remove a student by ID
     */
    public boolean removeStudent(String studentId) {
        Student student = studentMap.remove(studentId);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }
    
    /**
     * Find a student by ID
     */
    public Student findStudentById(String studentId) {
        return studentMap.get(studentId);
    }
    
    /**
     * Find students by name (partial match)
     */
    public List<Student> findStudentsByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public Student findStudentByEmail(String email) {
        if(email == null || email.isBlank()) {
            return null;
        }
        
        return students.stream()
                    .filter(s -> s.getEmail().equalsIgnoreCase(email))
                    .findFirst()
                    .orElse(null);
    }

    public List<Student> findStudentsByGpaRange(double min, double max)
    {
        if(min > max) {
            throw new IllegalArgumentException("Minimum GPA cannot be greater than maximum GPA");
        }

        if(min < 0.0 || max > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }

        return students.stream()
                .filter(s -> s.getGpa() >= min && s.getGpa() <= max)
                .toList();
    }

    public List<Student> findStudentsByEmailDomain(String domain)
    {
        if(domain == null || domain.isBlank()) {
            throw new IllegalArgumentException("Domain cannot be null or empty");
        }

        return students.stream()
                .filter(student -> student.getEmail().endsWith('@' + domain))
                .toList();
    }
    
    /**
     * Get all students sorted by name
     */
    public List<Student> getAllStudentsSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }
    
    /**
     * Get all students sorted by GPA (descending)
     */
    public List<Student> getAllStudentsSortedByGpa() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }
    
    /**
     * Get students with GPA above threshold
     */
    public List<Student> getStudentsWithHighGpa(double threshold) {
        return students.stream()
                .filter(s -> s.getGpa() >= threshold)
                .collect(Collectors.toList());
    }

    public List<Student> getAllStudentsSorted(Comparator<Student> comparator)
    {
        if(comparator == null)
            throw new IllegalArgumentException("Comparator cannot be null");

        return students.stream().sorted(comparator).toList();
    }

    public Map<String, Integer> getGpaDistribution()
    {
        return students.stream().collect(Collectors.groupingBy(s -> 
            {
                if(s.getGpa() >= 3.7) return "A";
                if(s.getGpa() >= 2.7) return "B";
                if(s.getGpa() >= 1.7) return "C";
                if(s.getGpa() >= 1) return "D";
                
                return "F";
            },
            HashMap::new,
            Collectors.summingInt(student -> 1)
        ));
    }

    public List<Student> getTopStudents(int n)
    {
        if(n <= 0)
            throw new IllegalArgumentException("Number of students must be greater than zero");

        return students.stream().sorted().limit(n).toList();
    }

    /**
     * 
     * @param percentile
     * @return Students above given percentile
     */
    public List<Student> getStudentsByGpaPercentile(double percentile)
    {
        if(percentile < 0 || percentile > 100) 
            throw new IllegalArgumentException("Percentile must be between 0 and 100");
        
        var gpaValues = students.stream()
                                .sorted(Comparator.comparingDouble(Student::getGpa))
                                .mapToDouble(Student::getGpa)
                                .toArray();

        if(gpaValues.length == 0) {
            return Collections.emptyList();
        }

        double value = percentile * gpaValues.length / 100;
        int index = Math.max(0, (int) Math.ceil(value) - 1);
        return students.stream().filter(s -> s.getGpa() >= gpaValues[index]).sorted().toList();
    }
    
    /**
     * Display all students
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in registry");
            return;
        }
        students.forEach(System.out::println);
    }
    
    /**
     * Get total number of students
     */
    public int count() {
        return students.size();
    }
    
    /**
     * Get average GPA
     */
    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }
    
    /**
     * Clear all students
     */
    public void clear() {
        students.clear();
        studentMap.clear();
    }
}
