package com.hpe.service;

import com.hpe.model.Employee;
import com.hpe.model.Employees;

public interface EmployeeService {

    // Declares the operation to retrieve all employees
    Employees getAllEmployees();

    // Declares the operation to add a new employee
    Employee addEmployee(Employee employee);

    // Declares the operation to update an employee
    Employee updateEmployee(String id, Employee employee);

    // Declares the operation to delete an employee
    boolean deleteEmployee(String id);
}