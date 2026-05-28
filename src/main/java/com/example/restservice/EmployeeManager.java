package com.example.restservice;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {

    private static Employees employees = new Employees(new ArrayList<>());

    static {

        List<Employee> employeeList = employees.getEmployees();

        employeeList.add(new Employee(
                "E101",
                "Pushkar",
                "Prajapati",
                "pushkar@gmail.com",
                "Software Intern"
        ));

        employeeList.add(new Employee(
                "E102",
                "Rahul",
                "Sharma",
                "rahul@gmail.com",
                "Backend Developer"
        ));

        employeeList.add(new Employee(
                "E103",
                "Aman",
                "Verma",
                "aman@gmail.com",
                "Cloud Engineer"
        ));
    }

    public static Employees getAllEmployees() {
        return employees;
    }

    public static void addEmployee(Employee employee) {
        employees.getEmployees().add(employee);
    }
}