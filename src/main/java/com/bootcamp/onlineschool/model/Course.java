package com.bootcamp.onlineschool.model;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;

import io.micrometer.common.lang.Nullable;

/**
 * Course class demonstrating:
 * - Encapsulation
 * - Validation
 * - Object equality
 */
public class Course {
    private final String courseId;
    private final String courseName;
    private final int credits;
    private String instructor;
    private final int maxStudents;
    private final int maxCapacity;
    private int enrolledStudents;
    private final Queue<Student> waitlist;

    public Course(String courseId, String courseName, int credits, String instructor, int maxStudents) {
        this(courseId, courseName, credits, instructor, maxStudents, 30);
    }
    
    public Course(String courseId, String courseName, int credits, String instructor, int maxStudents, int maxCapacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.instructor = instructor;
        this.maxStudents = maxStudents;
        this.maxCapacity = maxCapacity;
        this.waitlist = new ArrayDeque<>();
        this.enrolledStudents = 0;
    }
    
    public String getCourseId() {
        return courseId;
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public int getCredits() {
        return credits;
    }
    
    public String getInstructor() {
        return instructor;
    }
    
    public int getMaxStudents() {
        return maxStudents;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }
    
    public int getEnrolledStudents() {
        return enrolledStudents;
    }
    
    public int getAvailableSeats() {
        return maxStudents - enrolledStudents;
    }
    
    public boolean isFull() {
        return enrolledStudents >= maxStudents;
    }
    
    public synchronized boolean enrollStudent() {
        if (isFull()) {
            return false;
        }
        enrolledStudents++;
        return true;
    }
    
    public synchronized boolean unenrollStudent() {
        if (enrolledStudents <= 0) {
            return false;
        }

        if(!waitlist.isEmpty()) {
            waitlist.poll(); 
            return true;
        }

        enrolledStudents--;
        return true;
    }

    public boolean addToWaitlist(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if(!isFull()) {
            return false;
        }

        if(waitlist.size() >= maxCapacity) {
            return false;
        }
        
        return waitlist.offer(student);
    }

    public @Nullable Student peekWaitlist() {
        return waitlist.peek();
    }

    public Queue<Student> getWaitlist() {
        return new ArrayDeque<>(waitlist);
    }
    
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
    
    @Override
    public String toString() {
        return String.format("Course{id='%s', name='%s', credits=%d, instructor='%s', enrolled=%d/%d}",
                courseId, courseName, credits, instructor, enrolledStudents, maxStudents);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(courseId, course.courseId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }

    public static final Course MATH = new Course("MATH101", "Mathematics", 3, "Dr. Smith", 30);
    public static final Course PHYSICS = new Course("PHYS101", "Physics", 3, "Dr. Johnson", 30);
    public static final Course CHEMISTRY = new Course("CHEM101", "Chemistry", 3, "Dr. Williams", 30);
    public static final Course BIOLOGY = new Course("BIO101", "Biology", 3, "Dr. Brown", 30);
}
