package com.hpe.manager;

import java.util.Objects;

import org.springframework.stereotype.Component;

import com.hpe.model.Employee;
import com.hpe.model.Employees;

@Component
public class EmployeeManager {

    private final Employees employees = new Employees();

    // Initializes the employee list with existing records
    public EmployeeManager() {

        employees.getEmployeeList().add(
            new Employee("101", "Mukeswar", "Reddy",
                "mukeswar@gmail.com", "Software Engineer"));

        employees.getEmployeeList().add(
            new Employee("102", "Charankumar", "Reddy",
                "charna@gmail.com", "Java Developer"));

        employees.getEmployeeList().add(
            new Employee("103", "BalaKrishna", "Reddy",
                "balu@gmail.com", "Cloud Engineer"));

        employees.getEmployeeList().add(
            new Employee("104", "HariKrishna", "Reddy",
                "hari@gmail.com", "DevOps Engineer"));

        employees.getEmployeeList().add(
            new Employee("105", "Rohitha", "Reddy",
                "rohitha@gmail.com", "Business Analyst"));
    }

    // Returns all employee records
    public Employees getAllEmployees() {
        return employees;
    }

    // Adds a new employee to the existing list
    public Employee addEmployee(Employee employee) {
        employees.getEmployeeList().add(employee);
        return employee;
    }
    
 // Updates an existing employee using the employee ID
    public Employee updateEmployee(String id, Employee employee) {

        for (Employee existingEmployee : employees.getEmployeeList()) {

            if (Objects.equals(existingEmployee.getEmployee_id(), id)) {

                existingEmployee.setFirst_name(employee.getFirst_name());
                existingEmployee.setLast_name(employee.getLast_name());
                existingEmployee.setEmail(employee.getEmail());
                existingEmployee.setTitle(employee.getTitle());

                return existingEmployee;
            }
        }

        return null;
    }

    // Deletes an existing employee using the employee ID
    public boolean deleteEmployee(String id) {

        return employees.getEmployeeList()
                .removeIf(employee ->
                    Objects.equals(employee.getEmployee_id(), id));
    }
}