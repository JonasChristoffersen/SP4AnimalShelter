package org.animalshelter;

import java.util.ArrayList;
import java.util.HashMap;

public class AnimalShelter {
    private DataParser dataParser = new DataParser();
    private String name;
    private ArrayList<Animal> animals;
    private HashMap<String, Employee> employeeHashMap;
    private ArrayList<Cage> cages;
    private Employee currentUser;


    public AnimalShelter() {
        employeeHashMap = dataParser.makeEmployeeMap();
    }

    public void setCurrentUser(Employee currentUser) {
        this.currentUser = currentUser;
    }

    public HashMap<String, Employee> getEmployeeHashMap() {
        return employeeHashMap;
    }
}




