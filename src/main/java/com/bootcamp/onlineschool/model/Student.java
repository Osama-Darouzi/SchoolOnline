package com.bootcamp.onlineschool.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import com.bootcamp.onlineschool.Exceptions.AlreadyAssignedException;
import com.bootcamp.onlineschool.Exceptions.InvalidGradeException;
import com.bootcamp.onlineschool.Exceptions.NotAssignedException;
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
public class Student extends User implements Comparable<Student> {
    private int age;
    private final Map<Course, String> enrolledCourses;
    private double gpa;

    @JsonCreator
    public Student() {
        this("STU000", "Unknown", 0, "unknown@example.com", null, 0.0);
    }
    
    // Constructor with required fields
    public Student(String id, String name, int age, String email) {
        this(id, name, age, email, null, 0.0);
    }

    public Student(String id, String name, int age, String email, double gpa) {
        this(id, name, age, email, null, gpa );
    }
    
    // Constructor with all fields
    public Student(String id, String name, int age, String email, Map<Course, String> enrolledCourses, double gpa) {
        super(id, name, email);
        this.age = age;
        this.enrolledCourses = enrolledCourses != null ? new HashMap<>(enrolledCourses) : new HashMap<>();
        this.gpa = gpa;
    }
    
    // Getters and Setters
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (!isValidAge(age)) {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }

        this.age = age;
    }

    public Map<Course, String> getEnrolledCourses() {
        return new HashMap<>(enrolledCourses);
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
        return isValidId(id);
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
        return enrolledCourses.containsKey(course);
    }
    
    public boolean isEnrolledIn(String courseId)
    {
        return enrolledCourses.keySet().stream().anyMatch(c -> c.getCourseId().equals(courseId));
    }

    public void enrollInCourse(Course course) throws AlreadyAssignedException
    {
        if(course == null)
            throw new IllegalArgumentException("Course cannot be null");
        if(isEnrolledIn(course))
            throw new AlreadyAssignedException("Student is already enrolled in this course");

        enrolledCourses.put(course, null);
    }

    public void dropCourse(Course course) throws NotAssignedException
    {
        if(course == null)
            throw new IllegalArgumentException("Course cannot be null");
        if(!isEnrolledIn(course))
            throw new NotAssignedException("Student is not enrolled in this course");

        enrolledCourses.remove(course);
    }

    public void setGrade(Course course, String grade) throws NotAssignedException, InvalidGradeException
    {
        if(course == null)
            throw new IllegalArgumentException("Course cannot be null");
        if(!isEnrolledIn(course))
            throw new NotAssignedException("Student is not enrolled in this course");

        if (grade != null) 
            mapGrade(grade); // Just to validate the grade before assigning it
                
        enrolledCourses.put(course, grade);
    }

    public String getGrade(Course course) throws NotAssignedException
    {
        if(course == null)
            throw new IllegalArgumentException("Course cannot be null");
        if(!isEnrolledIn(course))
            throw new NotAssignedException("Student is not enrolled in this course");

        return enrolledCourses.get(course);
    }

    public int getTotalCredits()
    {
        return enrolledCourses.keySet().stream().mapToInt(Course::getCredits).sum();
    }

    public static double mapGrade(String grade) throws InvalidGradeException
    {
        if(grade == null)
            throw new InvalidGradeException("Grade cannot be null when mapping");
        
        if(grade.length() != 1)
            throw new InvalidGradeException("Grade must be a single character: " + grade);

        char gradeChar = grade.charAt(0);
        if(gradeChar < 'A' || gradeChar > 'F' || gradeChar == 'E')
            throw new InvalidGradeException("Invalid grade: " + grade);

        return 4.0 - (gradeChar - 'A' + (gradeChar == 'F' ? 1 : 0));
    }

    public static double calculateGpa(Map<Course, String> grades) throws InvalidGradeException
    {
        if(grades == null)
            throw new IllegalArgumentException("Grades map cannot be null when calculating GPA");

        double weightedSum = 0.0;
        int totalCredits = 0;
        
        for(var entry : grades.entrySet())
        {
            if(entry.getKey() == null)
                throw new IllegalArgumentException("Course cannot be null when calculating GPA");

            if(entry.getValue() == null)
                continue;

            double gradeValue = mapGrade(entry.getValue());
            weightedSum += gradeValue * entry.getKey().getCredits();
            totalCredits += entry.getKey().getCredits();
        }

        if(totalCredits == 0)
            return 0.0;

        return weightedSum / totalCredits;
    }

    public double calculateGpa() throws InvalidGradeException
    {
        setGpa(calculateGpa(enrolledCourses));
        return gpa;
    }

    @Override
    public String getRole() {
        return "Student";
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
        return Objects.equals(id, student.id);
    }
    
    @Override
    public int hashCode() 
    {
        return Objects.hash(id);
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

        return id.compareTo(other.id);
    }


}
