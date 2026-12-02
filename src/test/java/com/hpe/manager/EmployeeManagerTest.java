package com.hpe.manager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.hpe.model.Employee;
import com.hpe.model.Employees;

class EmployeeManagerTest {

    private EmployeeManager employeeManager;

    // Creates a fresh EmployeeManager before every test
    @BeforeEach
    void setUp() {
        employeeManager = new EmployeeManager();
    }

    // Tests retrieving all employees
    @Test
    void testGetAllEmployees() {

        Employees employees = employeeManager.getAllEmployees();

        assertNotNull(employees);
        assertEquals(5, employees.getEmployeeList().size());
    }

    // Tests adding a new employee
    @Test
    void testAddEmployee() {

        Employee employee = new Employee(
                "106",
                "Sai",
                "Reddy",
                "sai@example.com",
                "Backend Developer");

        Employee savedEmployee =
                employeeManager.addEmployee(employee);

        assertNotNull(savedEmployee);
        assertEquals("106", savedEmployee.getEmployee_id());

        assertEquals(6, employeeManager
                .getAllEmployees().getEmployeeList().size());

        assertTrue(employeeManager.getAllEmployees()
                .getEmployeeList().contains(savedEmployee));
    }

    // Tests updating an existing employee
    @Test
    void testUpdateEmployee() {

        Employee employee = new Employee(
                "101",
                "Mukeswar",
                "Reddy",
                "mukeswar@gmail.com",
                "Senior Java Developer");

        Employee updatedEmployee =
                employeeManager.updateEmployee("101", employee);

        assertNotNull(updatedEmployee);
        assertEquals("101", updatedEmployee.getEmployee_id());
        assertEquals("Mukeswar", updatedEmployee.getFirst_name());
        assertEquals("Reddy", updatedEmployee.getLast_name());
        assertEquals("mukeswar@gmail.com", updatedEmployee.getEmail());
        assertEquals("Senior Java Developer", updatedEmployee.getTitle());

        assertEquals(5, employeeManager
                .getAllEmployees().getEmployeeList().size());
    }

    // Tests updating a non-existing employee
    @Test
    void testUpdateEmployeeNotFound() {

        Employee employee = new Employee(
                "999",
                "Unknown",
                "Employee",
                "unknown@example.com",
                "Developer");

        Employee updatedEmployee =
                employeeManager.updateEmployee("999", employee);

        assertNull(updatedEmployee);

        assertEquals(5, employeeManager
                .getAllEmployees().getEmployeeList().size());
    }

    // Tests deleting an existing employee
    @Test
    void testDeleteEmployee() {

        boolean deleted = employeeManager.deleteEmployee("105");

        assertTrue(deleted);

        assertEquals(4, employeeManager
                .getAllEmployees().getEmployeeList().size());

        assertFalse(employeeManager.getAllEmployees()
                .getEmployeeList().stream()
                .anyMatch(employee ->
                    "105".equals(employee.getEmployee_id())));
    }

    // Tests deleting a non-existing employee
    @Test
    void testDeleteEmployeeNotFound() {

        boolean deleted = employeeManager.deleteEmployee("999");

        assertFalse(deleted);

        assertEquals(5, employeeManager
                .getAllEmployees().getEmployeeList().size());
    }
}