package org.phamtra.mapdemo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    int salary;

    public Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

public class FilterMapDemo {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<Employee>();
        employees.add(new Employee(1, "abc", 100000));
        employees.add(new Employee(2, "abcd", 200000));
        employees.add(new Employee(3, "abcde", 300000));
        employees.add(new Employee(4, "abcdef", 400000));

        //Collection -> stream -> Filter -> map -> collect
        //Combination of filter and map
        List<Integer> employeeSalaryList = employees.stream()
                .filter(employee -> employee.salary > 200000)
                .map(employee -> employee.salary)
                .collect(Collectors.toList());
        System.out.println(employeeSalaryList);

        //Combination of filter and map using forEach
        employees.stream()
                .filter(employee -> employee.salary > 200000)
                .map(employee -> employee.salary)
                .forEach(System.out::println);
    }
}
