package org.phamtra.flatmap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Student {
    String name;
    int id;
    String grade;

    public Student(String name, int id, String grade) {
        this.name = name;
        this.id = id;
        this.grade = grade;
    }
}

public class FlatMapDemo3 {

    public static void main(String[] args) {

        List<Student> studentList1 = new ArrayList<Student>();
        studentList1.add(new Student("abc", 1, "10"));
        studentList1.add(new Student("bcd", 2, "11"));
        studentList1.add(new Student("cde", 3, "12"));

        List<Student> studentList2 = new ArrayList<Student>();
        studentList2.add(new Student("abcd", 4, "13"));
        studentList2.add(new Student("bcde", 5, "14"));
        studentList2.add(new Student("cdef", 6, "15"));

        List<List<Student>> studentList = Arrays.asList(studentList1, studentList2);
        //without using stream flatmap
        for (List<Student> s : studentList) {
            for (Student student : s) {
                System.out.println(student.name);
            }
        }

        //with stream flatmap
        List<String> names = studentList.stream()
                .flatMap(students -> students.stream())
                .map(s -> s.name)
                .collect(Collectors.toList());

        System.out.println(names);
    }

}
