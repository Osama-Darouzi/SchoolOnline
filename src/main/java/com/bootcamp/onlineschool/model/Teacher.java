package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;
import com.bootcamp.onlineschool.Exceptions.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Teacher extends User 
{
    private String department;
    private final List<Course> coursesTaught;

    public Teacher(String id, String name, String email, String department) {
        this(id, name, email, department, null);
    }

    public Teacher(String id, String name, String email, String department, List<Course> coursesTaught) {
        super(id, name, email);
        this.department = department;
        this.coursesTaught = (coursesTaught != null) ? new ArrayList<>(coursesTaught) : new ArrayList<>();
    }

    public void setDepartment(String department) {
        this.department = department;
    }   

    public String getDepartment() {
        return department;
    }

    public List<Course> getCoursesTaught() {
        return new ArrayList<>(coursesTaught);
    }

    public void assignCourse(Course course) throws AlreadyAssignedException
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

    @Override
    public String getRole() {
        return "Teacher";
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;

        if(obj == null || getClass() != obj.getClass())
            return false;

        Teacher other = (Teacher)obj;
        return super.equals(other) && department.equals(other.department) && coursesTaught.equals(other.coursesTaught);
    }

    @Override
    public int hashCode() {
        int hash = super.hashCode();
        hash = hash * 31 + department.hashCode();
        hash = hash * 31 + coursesTaught.hashCode();
        return hash;
    }

    @Override
    public String toString()
    {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {return "Failed";}
    }
}
