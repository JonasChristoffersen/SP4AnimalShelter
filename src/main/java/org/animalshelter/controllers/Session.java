package org.animalshelter.controllers;

import org.animalshelter.Employee;

public class Session {
    private static Employee currentUser;


    public static Employee getCurrentEmployee() {
        Employee testEmployee = new Employee("Jonas tester testing", "JonasErCool", "123453212",
                "CodingCoolThings", "Testgade 123 3400 Hillerød", 87654321, "Male", 29800);
        return currentUser;
    }

    public static void setCurrentUser(Employee user) {
        currentUser = user;
    }
}
