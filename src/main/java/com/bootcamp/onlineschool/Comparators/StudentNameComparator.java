package com.bootcamp.onlineschool.Comparators;

import com.bootcamp.onlineschool.model.Student;

public class StudentNameComparator implements java.util.Comparator<Student>
{

    @Override
    public int compare(Student stu1, Student stu2) {
        return stu1.getName().compareToIgnoreCase(stu2.getName());
    }

}
