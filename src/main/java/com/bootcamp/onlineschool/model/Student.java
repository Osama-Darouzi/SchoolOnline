package com.bootcamp.onlineschool.model;

import java.util.Objects;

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
    private String email;
    private double gpa;

    @JsonCreator
    public Student() {
        
    }
    
    // Constructor with required fields
    public Student(String studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.gpa = 0.0;
    }
    
    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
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
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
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
    @JsonIgnore 
    public boolean isValidEmail() {
        return email != null && email.contains("@") && email.contains(".");
    }
    
    public static boolean isValidId(String Id)
    {
        return Id.startsWith("STU");
    }

    @JsonIgnore
    public boolean isValidId()
    {
        return isValidId(studentId);
    }

    @Override
    public String toString() {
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    @Override
    public int compareTo(Student other) {
        int cmp = Double.compare(other.gpa, gpa);
        if(cmp != 0) 
            return cmp;

        cmp = name.compareTo(other.name);
        if(cmp != 0)
            return cmp;

        return studentId.compareTo(other.studentId);
    }
}
