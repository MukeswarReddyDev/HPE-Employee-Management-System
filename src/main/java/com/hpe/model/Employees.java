package com.hpe.model;

import java.util.ArrayList;
import java.util.List;

public class Employees {

    private List<Employee> employeeList;

    // Returns the employee list and initializes it if null
    public List<Employee> getEmployeeList() {

        if (employeeList == null) {
            employeeList = new ArrayList<>();
        }

        return employeeList;
    }

    // Sets the employee list with the given list of employees
    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }
}