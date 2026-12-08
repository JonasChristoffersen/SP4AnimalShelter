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

    public Employee(String name,int empoyeeID, String username, String password) {
        this.name = name;
        this.employeeID = empoyeeID;
        this. username= username;
        this.password = password;
    }

    public String getPassword() {
        return password;
    }
}
