package org.animalshelter.controllers;

import org.animalshelter.Employee;

public class Session {
    private  Employee currentUser;


    public  Employee getCurrentEmployee() {
        return currentUser;
    }

    public  void setCurrentUser(Employee user) {
        currentUser = user;
    }
}
