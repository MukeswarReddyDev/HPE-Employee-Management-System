package com.hpe.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hpe.manager.EmployeeManager;
import com.hpe.model.Employee;
import com.hpe.model.Employees;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeManager employeeManager;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    // Tests retrieving all employees
    @Test
    void testGetAllEmployees() {

        Employees employees = new Employees();

        Employee employee = new Employee(
                "101",
                "Mukeswar",
                "Reddy",
                "mukeswar@gmail.com",
                "Software Engineer");

        employees.getEmployeeList().add(employee);

        when(employeeManager.getAllEmployees())
                .thenReturn(employees);

        Employees result = employeeService.getAllEmployees();

        assertNotNull(result);
        assertEquals(1, result.getEmployeeList().size());
        assertEquals("101", result.getEmployeeList()
                .get(0).getEmployee_id());

        verify(employeeManager, times(1)).getAllEmployees();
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

        when(employeeManager.addEmployee(employee))
                .thenReturn(employee);

        Employee result = employeeService.addEmployee(employee);

        assertNotNull(result);
        assertEquals("106", result.getEmployee_id());
        assertEquals("Sai", result.getFirst_name());

        verify(employeeManager, times(1))
                .addEmployee(employee);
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

        when(employeeManager.updateEmployee("101", employee))
                .thenReturn(employee);

        Employee result =
                employeeService.updateEmployee("101", employee);

        assertNotNull(result);
        assertEquals("101", result.getEmployee_id());
        assertEquals("Senior Java Developer", result.getTitle());

        verify(employeeManager, times(1))
                .updateEmployee("101", employee);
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

        when(employeeManager.updateEmployee("999", employee))
                .thenReturn(null);

        Employee result =
                employeeService.updateEmployee("999", employee);

        assertNull(result);

        verify(employeeManager, times(1))
                .updateEmployee("999", employee);
    }

    // Tests deleting an existing employee
    @Test
    void testDeleteEmployee() {

        when(employeeManager.deleteEmployee("105"))
                .thenReturn(true);

        boolean result = employeeService.deleteEmployee("105");

        assertTrue(result);

        verify(employeeManager, times(1))
                .deleteEmployee("105");
    }

    // Tests deleting a non-existing employee
    @Test
    void testDeleteEmployeeNotFound() {

        when(employeeManager.deleteEmployee("999"))
                .thenReturn(false);

        boolean result = employeeService.deleteEmployee("999");

        assertFalse(result);

        verify(employeeManager, times(1))
                .deleteEmployee("999");
    }
}