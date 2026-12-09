package org.animalshelter.controllers;

import org.animalshelter.*;

public class LoginFacade {
    /*private AuthenticateService authenticateService = new AuthenticateService();*/
    private AnimalShelter animalShelter;
    private DataParser dataParser;

    public LoginFacade(AnimalShelter animalShelter, DataParser dataParser) {
        this.animalShelter = animalShelter;
        this.dataParser = dataParser;
    }




    public boolean logInUser(String username, String password) {
        Employee employee = animalShelter.getEmployeeHashMap().get(username);
        if (employee != null && dataParser.correct(password, employee.getPassword())) {
           Session.setCurrentUser(employee);
           return true;
        }
        return false;
    }
}


