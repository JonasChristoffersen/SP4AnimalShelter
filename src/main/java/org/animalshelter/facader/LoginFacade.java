package org.animalshelter.facader;

import org.animalshelter.*;

public class LoginFacade {

    private AuthenticateService authenticateService = new AuthenticateService();
    private AnimalShelter animalShelter = new AnimalShelter();
    private DataParser dataParser = new DataParser();
    public boolean logInUser(String username, String password) {
        Employee employee = animalShelter.getEmployeeHashMap().get(username);
        password = dataParser.hashPassword(password);
        return employee != null && employee.getPassword().equals(password);


    }
}


