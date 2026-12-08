package org.animalshelter.controllers;

import org.animalshelter.Employee;

public class Session {
    private static Employee currentUser;


    public static Employee getCurrentEmployee() {
        return currentUser;
    }

    public static void setCurrentUser(Employee user) {
        currentUser = user;
    }
}
