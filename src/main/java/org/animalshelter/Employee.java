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

    private static int empCounter = 0;

    public Employee(String name, String username, String password, String title, LocalDateTime firstDay, LocalDateTime birthday, String address, int phoneNumber, String gender) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.title = title;
        this.firstDay = firstDay;
        this.birthDay = birthday;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.employeeID += 1;
        empCounter++;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public LocalDateTime getBirthDay() {
        return birthDay;
    }

    public LocalDateTime getFirstDay() {
        return firstDay;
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
}