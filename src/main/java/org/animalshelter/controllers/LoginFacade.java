package org.animalshelter.controllers;

import org.animalshelter.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class LoginFacade {
    private Session session;
    private AnimalShelter animalShelter;
    private BCryptPasswordEncoder encoder;

    public LoginFacade(AnimalShelter animalShelter, BCryptPasswordEncoder encoder, Session session) {
        this.animalShelter = animalShelter;
        this.encoder = encoder;
        this.session = session;
    }

    public boolean logInUser(String username, String password) {
        Employee employee = animalShelter.getEmployeeHashMap().get(username);
        if (employee != null && encoder.matches(password, employee.getPassword())) {
           session.setCurrentUser(employee);
           return true;
        }
        return false;
    }
}


