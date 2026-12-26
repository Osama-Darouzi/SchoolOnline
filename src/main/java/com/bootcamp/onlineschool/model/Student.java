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
        setGpa(gpa);
    }

    // Prototype Constructor
    public Student(Student other) {
        this(other.getId(), other.getName(), other.getEmail(), other.getGpa());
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
    public static final Student BOB = new Student("STU002", "Bob Johnson", "bob.johnson@example.com", 3.0);
    public static final Student CHARLIE = new Student("STU003", "Charlie Brown", "charlie.brown@example.com", 2.8);
    public static final Student BESHER = new Student("STU004", "Besher Ahmed", "besher.ahmed@example.com", 2.5);
    public static final Student FATIMA = new Student("STU005", "Fatima Khan", "fatima.khan@example.com", 3.0);
    public static final Student MOHAMMED = new Student("STU006", "Mohammed Ali", "mohammed.ali@example.com", 3.5);
    public static final Student AHMED = new Student("STU007", "Ahmed Hassan", "ahmed.hassan@example.com", 4.0);
    public static final Student SARA = new Student("STU008", "Sara Mohamed", "sara.mohamed@example.com", 3.5);
    public static final Student MARK = new Student("STU009", "Mark Williams", "mark.williams@example.com", 3.0);
    public static final Student MARY = new Student("STU010", "Mary Harris", "mary.harris@example.com", 3.5);
    public static final Student JOHN = new Student("STU011", "John Smith", "john.smith@example.com", 3.0);
    public static final Student JANE = new Student("STU012", "Jane Smith", "jane.smith@example.com", 3.5);
    public static final Student EMILY = new Student("STU013", "Emily Johnson", "emily.johnson@example.com", 3.5);
    public static final Student DAVID = new Student("STU014", "David Brown", "david.brown@example.com", 3.0);
    public static final Student LISA = new Student("STU015", "Lisa Davis", "lisa.davis@example.com", 3.5);
}
