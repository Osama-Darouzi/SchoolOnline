package com.bootcamp.onlineschool.Comparators;

import com.bootcamp.onlineschool.model.Student;

public class StudentGpaNameComparator implements java.util.Comparator<Student>
{

    @Override
    public int compare(Student stu1, Student stu2) {
        int cmp = Double.compare(stu2.getGpa(), stu1.getGpa());

        if (cmp != 0) 
            return cmp;

        return new StudentNameComparator().compare(stu1, stu2);
    }

}