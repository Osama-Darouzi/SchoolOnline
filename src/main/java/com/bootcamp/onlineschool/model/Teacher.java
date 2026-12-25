package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;

import com.bootcamp.onlineschool.Exceptions.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.micrometer.common.lang.NonNull;

public class Teacher extends User 
{
    private String department;
    private int yearsOfExperience;
    private final List<Course> coursesTaught;

    public Teacher(String id, String name, String email, String department) {
        this(id, name, email, department, 0, null);
    }

    public Teacher(String id, String name, String email, String department,
         int yearsOfExperience, List<Course> coursesTaught) {
        super(id, name);
        setEmail(email);
        this.department = department;
        setYearsOfExperience(yearsOfExperience);
        this.coursesTaught = (coursesTaught != null) ? new ArrayList<>(coursesTaught) : new ArrayList<>();
    }

    /**
     * Prototype Constructor
     */
    public Teacher(Teacher other) {
        this(other.getId(), other.getName(), other.getEmail(), other.getDepartment(), other.getYearsOfExperience(), other.getCoursesTaught());
    }

    @Override
    public void setEmail(String email) {
        if(email == null)
            throw new IllegalArgumentException("Email cannot be null");

        if(!email.contains("@"))
            throw new IllegalArgumentException("Invalid email format");

        super.setEmail(email);
    }

    public void setDepartment(String department) {
        this.department = department;
    }   

    public String getDepartment() {
        return department;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if(yearsOfExperience < 0)
            throw new IllegalArgumentException("Years of experience cannot be negative");

        this.yearsOfExperience = yearsOfExperience;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public List<Course> getCoursesTaught() {
        return new ArrayList<>(coursesTaught);
    }

    public int getCourseCount()
    {
        return coursesTaught.size();
    }

    public void addCourse(Course course) throws AlreadyAssignedException
    {
        if(course == null)
            throw new IllegalArgumentException("Course cannot be null");
        
        if(coursesTaught.contains(course))
            throw new AlreadyAssignedException("Course is already assigned to this teacher");

        coursesTaught.add(course);
    }

    public void removeCourse(Course course) throws NotAssignedException
    {
        if(course == null)
            throw new IllegalArgumentException("Course cannot be null");
        
        if(!coursesTaught.contains(course))
            throw new NotAssignedException("Course is not assigned to this teacher");

        coursesTaught.remove(course);
    }

    public static boolean isExperienced(int yearsOfExperience) {
        if(yearsOfExperience < 0)
            throw new IllegalArgumentException("Years of experience cannot be negative");

        return yearsOfExperience >= 5;
    }

    public static boolean isExperienced(@NonNull Teacher teacher) {
        if(teacher == null)
            throw new IllegalArgumentException("Teacher cannot be null");

        return isExperienced(teacher.getYearsOfExperience());
    }

    public boolean isExperienced()
    {
        return isExperienced(this);
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    @Override
    public String toString()
    {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException(User.TO_STRING_FAILED + "(%s)".formatted(getRole()));
        }
    }

    public static final Teacher JOHN = new Teacher("TCH001", "John Doe", "john.doe@example.com", "Math", 5, null);
    public static final Teacher JANE = new Teacher("TCH002", "Jane Doe", "jane.doe@example.com", "Science", 3, null);
}