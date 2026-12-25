package com.bootcamp.onlineschool.model;

import java.util.Objects;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends User {
    private double gpa;
    
    // Constructor with required fields
    public Student(String id, String name, String email) {
        this(id, name, email, 0.0);
    }
    
    // Constructor with all fields
    public Student(String id, String name, String email, double gpa) {
        super(id, name, email);
        this.gpa = gpa;
    }
    
    // Getters and Setters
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
        return email != null && email.contains("@") && email.contains(".");
    }

    public boolean isValidEmail()
    {
        return isValidEmail(email);
    }
    
    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f}", 
                id, name, email, gpa);
    }
    
    @Override
    public String getRole() {
        return "Student";
    }

    public static final Student ALICE = new Student("STU001", "Alice Smith", "alice.smith@example.com", 3.5);
}
