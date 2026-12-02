package com.hpe.controller;

import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.hpe.model.Employee;
import com.hpe.model.Employees;
import com.hpe.service.EmployeeService;

@ExtendWith(MockitoExtension.class)
class EmployeeControllerTest {

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private EmployeeController employeeController;

    private MockMvc mockMvc;

    // Initializes MockMvc before every test
    @BeforeEach
    void setUp() {

        mockMvc = MockMvcBuilders
                .standaloneSetup(employeeController)
                .build();
    }

    // Tests retrieving all employees using GET
    @Test
    void testGetAllEmployees() throws Exception {

        Employees employees = new Employees();

        Employee employee = new Employee(
                "101",
                "Mukeswar",
                "Reddy",
                "mukeswar@gmail.com",
                "Software Engineer");

        employees.getEmployeeList().add(employee);

        when(employeeService.getAllEmployees())
                .thenReturn(employees);

        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employeeList.length()")
                        .value(1))
                .andExpect(jsonPath("$.employeeList[0].employee_id")
                        .value("101"));

        verify(employeeService, times(1))
                .getAllEmployees();
    }

    // Tests adding a new employee using POST
    @Test
    void testAddEmployee() throws Exception {

        Employee employee = new Employee(
                "106",
                "Sai",
                "Reddy",
                "sai@example.com",
                "Backend Developer");

        when(employeeService.addEmployee(any(Employee.class)))
                .thenReturn(employee);

        String employeeJson = """
                {
                    "employee_id": "106",
                    "first_name": "Sai",
                    "last_name": "Reddy",
                    "email": "sai@example.com",
                    "title": "Backend Developer"
                }
                """;

        mockMvc.perform(post("/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(employeeJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.employee_id").value("106"))
                .andExpect(jsonPath("$.first_name").value("Sai"))
                .andExpect(jsonPath("$.title")
                        .value("Backend Developer"));

        verify(employeeService, times(1))
                .addEmployee(any(Employee.class));
    }

    // Tests updating an existing employee using PUT
    @Test
    void testUpdateEmployee() throws Exception {

        Employee employee = new Employee(
                "101",
                "Mukeswar",
                "Reddy",
                "mukeswar@gmail.com",
                "Senior Java Developer");

        when(employeeService.updateEmployee(
                eq("101"), any(Employee.class)))
                .thenReturn(employee);

        String employeeJson = """
                {
                    "first_name": "Mukeswar",
                    "last_name": "Reddy",
                    "email": "mukeswar@gmail.com",
                    "title": "Senior Java Developer"
                }
                """;

        mockMvc.perform(put("/employees/101")
                .contentType(MediaType.APPLICATION_JSON)
                .content(employeeJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employee_id").value("101"))
                .andExpect(jsonPath("$.title")
                        .value("Senior Java Developer"));

        verify(employeeService, times(1))
                .updateEmployee(eq("101"), any(Employee.class));
    }

    // Tests updating a non-existing employee using PUT
    @Test
    void testUpdateEmployeeNotFound() throws Exception {

        when(employeeService.updateEmployee(
                eq("999"), any(Employee.class)))
                .thenReturn(null);

        String employeeJson = """
                {
                    "first_name": "Unknown",
                    "last_name": "Employee",
                    "email": "unknown@example.com",
                    "title": "Developer"
                }
                """;

        mockMvc.perform(put("/employees/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(employeeJson))
                .andExpect(status().isNotFound());

        verify(employeeService, times(1))
                .updateEmployee(eq("999"), any(Employee.class));
    }

    // Tests deleting an existing employee using DELETE
    @Test
    void testDeleteEmployee() throws Exception {

        when(employeeService.deleteEmployee("105"))
                .thenReturn(true);

        mockMvc.perform(delete("/employees/105"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        verify(employeeService, times(1))
                .deleteEmployee("105");
    }

    // Tests deleting a non-existing employee using DELETE
    @Test
    void testDeleteEmployeeNotFound() throws Exception {

        when(employeeService.deleteEmployee("999"))
                .thenReturn(false);

        mockMvc.perform(delete("/employees/999"))
                .andExpect(status().isNotFound());

        verify(employeeService, times(1))
                .deleteEmployee("999");
    }
}