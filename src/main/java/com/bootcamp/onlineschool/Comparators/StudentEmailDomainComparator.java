package com.bootcamp.onlineschool.Comparators;

import com.bootcamp.onlineschool.model.Student;

public class StudentEmailDomainComparator implements java.util.Comparator<Student>
{

    @Override
    public int compare(Student stu1, Student stu2) {
        String domain1 = stu1.getEmail().substring(stu1.getEmail().indexOf("@") + 1);
        String domain2 = stu2.getEmail().substring(stu2.getEmail().indexOf("@") + 1);

        int cmp = domain1.compareTo(domain2);
        
        if(cmp != 0)
            return cmp;

        return new StudentNameComparator().compare(stu1, stu2);
    }

}