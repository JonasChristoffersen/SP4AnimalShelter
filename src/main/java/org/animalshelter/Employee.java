package org.animalshelter;

import java.time.LocalDateTime;

public class Employee {
    private String name;
    private int employeeID;
    private String username;
    private String password;
    private String title;
    private LocalDateTime firstDay;
    private LocalDateTime birthDay;
    private String address;
    private int phoneNumber;
    private String gender;
    private int salary;

    public Employee(String name, int employeeID, String username, String password) {
        this.name = name;
        this.employeeID = employeeID;
        this. username= username;
        this.password = password;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public String getTitle() {
        return title;
    }

    public String getUsername() {
        return username;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public LocalDateTime getBirthDay() {
        return birthDay;
    }

    public LocalDateTime getFirstDay() {
        return firstDay;
    }

    public int getSalary() {
        return salary;
    }



    public String getPassword() {
        return password;
    }
}
