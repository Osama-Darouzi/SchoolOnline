package com.bootcamp.onlineschool.model;

import java.lang.runtime.ObjectMethods;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Course 
{
    private String courseId;
    private String name;
    private int credits;

    @JsonCreator
    public Course() 
    {
        this("COURSE000", "Unknown", 0);
    }

    public Course(String courseId, String courseName)
    {
        this(courseId, courseName, 0);
    }
    
    public Course(String courseId, String courseName, int credits)
    {
        this.courseId = courseId;
        this.name = courseName;
        this.credits = credits;
    }

    public void setCourseId(String courseId) 
    {
        this.courseId = courseId;
    }
    public String getCourseId() 
    {
        return courseId;
    }
    
    public void setName(String courseName) 
    {
        this.name = courseName;
    }
    public String getName() 
    {
        return name;
    }

    public void setCredits(int credits) 
    {
        this.credits = credits;
    }
    public int getCredits() 
    {
        return credits;
    }

    @Override
    public int hashCode()
    {
        int hash = 13;
        hash = 37 * hash + (courseId != null ? courseId.hashCode() : 0);
        hash = 37 * hash + (name != null ? name.hashCode() : 0);
        hash = 37 * hash + Integer.hashCode(credits);
        return hash;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || !obj.getClass().equals(this.getClass()))
            return false;

        Course other = (Course) obj;
        return courseId == other.courseId 
            && name == other.name
            && credits == other.credits;
    }

    @Override
    public String toString()
    {
        ObjectMapper mapper = new ObjectMapper();
        try
        {
            return mapper.writeValueAsString(this);
        }
        catch(Exception e)
        {
            return "Failed";
        }
    }
}
