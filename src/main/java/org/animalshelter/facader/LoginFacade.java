package org.animalshelter.facader;

import org.animalshelter.*;

public class LoginFacade {

    private AuthenticateService authenticateService = new AuthenticateService();
    private AnimalShelter animalShelter = new AnimalShelter();
    private DataParser dataParser = new DataParser();
    public boolean logInUser(String username, String password) {
        Employee employee = animalShelter.getEmployeeHashMap().get(username);
        if (employee != null && dataParser.correct(password, employee.getPassword())) {
           animalShelter.setCurrentUser(employee);
           return true;
        }
        return false;
    }
}


