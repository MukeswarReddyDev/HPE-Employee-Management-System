package com.hpe.model;

public class Employee {

    private String employee_id;
    private String first_name;
    private String last_name;
    private String email;
    private String title;

    // Creates an empty employee object
    public Employee() {
    }

    // Initializes employee details
    public Employee(String employee_id, String first_name,
            String last_name, String email, String title) {

        this.employee_id = employee_id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
        this.title = title;
    }

    // Returns the employee ID
    public String getEmployee_id() {
        return employee_id;
    }

    // Sets the employee ID
    public void setEmployee_id(String employee_id) {
        this.employee_id = employee_id;
    }

    // Returns the first name
    public String getFirst_name() {
        return first_name;
    }

    // Sets the first name
    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    // Returns the last name
    public String getLast_name() {
        return last_name;
    }

    // Sets the last name
    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    // Returns the email address
    public String getEmail() {
        return email;
    }

    // Sets the email address
    public void setEmail(String email) {
        this.email = email;
    }

    // Returns the employee title
    public String getTitle() {
        return title;
    }

    // Sets the employee title
    public void setTitle(String title) {
        this.title = title;
    }
}