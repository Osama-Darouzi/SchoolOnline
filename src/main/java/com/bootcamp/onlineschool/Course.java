package com.bootcamp.onlineschool;

import java.util.Optional;

import com.bootcamp.onlineschool.Exceptions.RegistrationException;
import com.bootcamp.onlineschool.model.Student;

public class Course extends StudentRegistry
{
    private String courseId;
    private String courseName;
    private int credits;
    private final GradeBook gradeBook;

    public Course(String courseId, String courseName)
    {
        this(courseId, courseName, 0, new GradeBook());
    }

    Course(String courseId, String courseName, int credits)
    {
        this(courseId, courseName, credits, new GradeBook());
    }

    public Course(String courseId, String courseName, int credits, GradeBook gradeBook)
    {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.gradeBook = gradeBook;
    }

    public void setCourseId(String courseId) 
    {
        this.courseId = courseId;
    }
    public String getCourseId() 
    {
        return courseId;
    }
    
    public void setCourseName(String courseName) 
    {
        this.courseName = courseName;
    }
    public String getCourseName() 
    {
        return courseName;
    }

    public void setCredits(int credits) 
    {
        this.credits = credits;
    }
    public int getCredits() 
    {
        return credits;
    }

    public GradeBook getGradeBook() 
    {
        return gradeBook;
    }

    @Override
    public void addStudent(Student student) 
    {
        try
        {
            if(findStudentById(student.getStudentId()) == null)
                throw new RegistrationException("Student with number " + student.getStudentId() + " already exists." );
        }
        catch (RegistrationException e){System.err.println(e.getMessage());}
        super.addStudent(student);
    }
}
