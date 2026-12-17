package com.bootcamp.onlineschool.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.bootcamp.onlineschool.Exceptions.EnrollmentException;
import com.bootcamp.onlineschool.Exceptions.NotEnrolledException;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student implements Comparable<Student> {
    private String studentId;
    private String name;
    private int age;
    private String email;
    private final Set<Course> enrolledCourses;
    private double gpa;

    @JsonCreator
    public Student() {
        this("STU000", "Unknown", 0, "unknown@example.com", null, 0.0);
    }
    
    // Constructor with required fields
    public Student(String studentId, String name, int age, String email) {
        this(studentId, name, age, email, null, 0.0);
    }

    public Student(String studentId, String name, int age, String email, double gpa) {
        this(studentId, name, age, email, null, gpa );
    }
    
    // Constructor with all fields
    public Student(String studentId, String name, int age, String email, Set<Course> enrolledCourses, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.email = email;
        this.enrolledCourses = enrolledCourses != null ? new HashSet<>(enrolledCourses) : new HashSet<>();
        this.gpa = gpa;
    }
    
    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (!isValidAge(age)) {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }

        this.age = age;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Course> getEnrolledCourses() {
        return new HashSet<>(enrolledCourses);
    }
    
    public double getGpa() {
        return gpa;
    }
    
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }
    
    // Validate email format
    public static boolean isValidEmail(String email) {
        if(email == null) return false;
        
        var emailSplit = email.split("@");
        if(emailSplit.length != 2) return false;
        return emailSplit[1].equals("school.edu");
    }
    
    @JsonIgnore 
    public boolean isValidEmail()
    {
        return isValidEmail(email);
    }
    
    public static boolean isValidId(String id)
    {
        return id.startsWith("STU");
    }

    @JsonIgnore
    public boolean isValidId()
    {
        return isValidId(studentId);
    }

    public static boolean isValidAge(int age)
    {
        return age >= 16 && age <= 100;
    }

    @JsonIgnore
    public boolean isValidAge()
    {
        return isValidAge(age);
    }

    public boolean isEnrolledIn(Course course)
    {
        return enrolledCourses.contains(course);
    }
    
    public boolean isEnrolledIn(String courseId)
    {
        return enrolledCourses.stream().anyMatch(c -> c.getCourseId().equals(courseId));
    }

    public void enrollInCourse(Course course) throws EnrollmentException
    {
        if(course == null)
            throw new IllegalArgumentException("Course cannot be null");
        if(isEnrolledIn(course))
            throw new EnrollmentException("Student is already enrolled in this course");

        enrolledCourses.add(course);
    }

    public void dropCourse(Course course) throws NotEnrolledException
    {
        if(course == null)
            throw new IllegalArgumentException("Course cannot be null");
        if(!isEnrolledIn(course))
            throw new NotEnrolledException("Student is not enrolled in this course");

        enrolledCourses.remove(course);
    }

    public int getTotalCredits()
    {
        return enrolledCourses.stream().mapToInt(Course::getCredits).sum();
    }

    @Override
    public String toString() 
    {
        ObjectMapper mapper = new ObjectMapper();
        try
        {
            return mapper.writeValueAsString(this);
        }
        catch(JsonProcessingException e)
        {
            return "Failed";
        }
    }
    
    @Override
    public boolean equals(Object o) 
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }
    
    @Override
    public int hashCode() 
    {
        return Objects.hash(studentId);
    }

    @Override
    public int compareTo(Student other) 
    {
        int cmp = Double.compare(other.gpa, gpa);
        if(cmp != 0) 
            return cmp;

        cmp = name.compareTo(other.name);
        if(cmp != 0)
            return cmp;

        return studentId.compareTo(other.studentId);
    }
}
