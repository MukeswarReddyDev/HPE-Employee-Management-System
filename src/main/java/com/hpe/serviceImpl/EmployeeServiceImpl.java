package com.hpe.serviceImpl;

import org.springframework.stereotype.Service;

import com.hpe.manager.EmployeeManager;
import com.hpe.model.Employee;
import com.hpe.model.Employees;
import com.hpe.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeManager employeeManager;

    // Injects EmployeeManager through constructor injection
    public EmployeeServiceImpl(EmployeeManager employeeManager) {
        this.employeeManager = employeeManager;
    }

    // Retrieves all employees from the manager
    @Override
    public Employees getAllEmployees() {
        return employeeManager.getAllEmployees();
    }

    // Adds a new employee through the manager
    @Override
    public Employee addEmployee(Employee employee) {
        return employeeManager.addEmployee(employee);
    }

    // Updates an existing employee through the manager
    @Override
    public Employee updateEmployee(String id, Employee employee) {
        return employeeManager.updateEmployee(id, employee);
    }

    // Deletes an existing employee through the manager
    @Override
    public boolean deleteEmployee(String id) {
        return employeeManager.deleteEmployee(id);
    }
}