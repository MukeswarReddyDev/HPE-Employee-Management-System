package com.hpe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.hpe.model.Employee;

class EmployeeTest {

    // Tests the parameterized constructor
    @Test
    void testEmployeeConstructor() {

        Employee employee = new Employee(
                "106",
                "Sai",
                "Reddy",
                "sai@example.com",
                "Backend Developer");

        assertEquals("106", employee.getEmployee_id());
        assertEquals("Sai", employee.getFirst_name());
        assertEquals("Reddy", employee.getLast_name());
        assertEquals("sai@example.com", employee.getEmail());
        assertEquals("Backend Developer", employee.getTitle());
    }

    // Tests all getter and setter methods
    @Test
    void testGettersAndSetters() {

        Employee employee = new Employee();

        employee.setEmployee_id("107");
        employee.setFirst_name("Arjun");
        employee.setLast_name("Reddy");
        employee.setEmail("arjun@example.com");
        employee.setTitle("Java Developer");

        assertEquals("107", employee.getEmployee_id());
        assertEquals("Arjun", employee.getFirst_name());
        assertEquals("Reddy", employee.getLast_name());
        assertEquals("arjun@example.com", employee.getEmail());
        assertEquals("Java Developer", employee.getTitle());
    }
}