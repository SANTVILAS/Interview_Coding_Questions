package module10_java8_Streams.most_imp_really_asked;

/*Department-wise grouping
        ↓
Find max salary employee in each group
        ↓
Return employee name*/


import java.util.*;
import java.util.stream.Collectors;

import static java.util.Comparator.comparing;

class Employee {
    private String name;
    private String department;
    private double salary;

    // Constructor, Getters


    public Employee(String name, String department, double salary) {

        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}

public class Test02_Employee_Name_Max_Sal_Each_Department {


    static void main() {

        List<Employee> employees = Arrays.asList(
                new Employee("John", "IT", 70000),
                new Employee("David", "IT", 90000),
                new Employee("Sam", "HR", 50000),
                new Employee("Mike", "HR", 65000),
                new Employee("Tom", "Finance", 80000)
        );

        // Max Salary department wise

        Map<String, String> result = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                                e -> e.map(Employee::getName).orElse(null)
                        )
                ));

        System.out.println(result);

        //1. Count employees department-wise

       java.util.Map<String,Long> map = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));

        System.out.println(map);


        //Count male/female employees

/*
        Map<String, Long> result = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getGender,
                        Collectors.counting()
                ));*/
    }



}
