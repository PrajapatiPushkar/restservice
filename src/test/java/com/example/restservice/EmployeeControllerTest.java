package com.example.restservice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeControllerTest {

    @Test
    public void testGetEmployees() {

        Employees employees = EmployeeManager.getAllEmployees();

        assertNotNull(employees);

        assertTrue(employees.getEmployees().size() >= 3);
    }

    @Test
    public void testAddEmployee() {

        Employee employee = new Employee(
                "E104",
                "Rohit",
                "Singh",
                "rohit@gmail.com",
                "Java Developer"
        );

        EmployeeManager.addEmployee(employee);

        boolean found = false;

        for (Employee emp : EmployeeManager.getAllEmployees().getEmployees()) {

            if (emp.getEmployee_id().equals("E104")) {
                found = true;
                break;
            }
        }

        assertTrue(found);
    }
}