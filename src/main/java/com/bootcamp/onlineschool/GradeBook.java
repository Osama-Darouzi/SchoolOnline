package com.bootcamp.onlineschool;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import com.bootcamp.onlineschool.model.Student;

public class GradeBook 
{
    private final TreeMap<Student, Double> grades;

    public GradeBook() 
    {
        this.grades = new TreeMap<>((s1, s2) -> s1.getStudentId().compareTo(s2.getStudentId()));
    }

    public GradeBook(Map<Student, Double> grades) 
    {
        this.grades = new TreeMap<>((s1, s2) -> s1.getStudentId().compareTo(s2.getStudentId()));
        this.grades.putAll(grades);
    }

    public void addGrade(Student student, double grade) 
    {
        grades.putIfAbsent(student, grade);
    }

    public void modifyGrade(Student student, double grade) 
    {
        grades.put(student, grade);
    }

    public Double getGrade(Student student) 
    {
        if(student == null || !grades.containsKey(student)) 
        {
            return null;
        }

        return grades.get(student);
    }

    public List<Student> findGreaterThan(double grade)
    {
        return grades.sequencedEntrySet().stream()
                .filter(entry -> entry.getValue() >= grade)
                .map(Entry::getKey)
                .toList();
    }

    public List<Student> findLessThan(double grade)
    {
        return grades.sequencedEntrySet().stream()
                .filter(entry -> entry.getValue() <= grade)
                .map(Entry::getKey)
                .toList();
    }

    public List<Student> findEqualTo(double grade)
    {
        return grades.sequencedEntrySet().stream()
                .filter(entry -> entry.getValue() == grade)
                .map(Entry::getKey)
                .toList();
    }
}
