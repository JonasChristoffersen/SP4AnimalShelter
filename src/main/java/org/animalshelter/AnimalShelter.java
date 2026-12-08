package org.animalshelter;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.HashMap;

public class AnimalShelter {
    private DataParser dataParser = new DataParser();
    private String name;
    //private ArrayList<Animal> animals;
    private ObservableList<Animal> animals;
    private ArrayList<Employee> employees;
    private ArrayList<Cage> cages;
    private Employee currentUser;

    public AnimalShelter() {
        animals = FXCollections.observableArrayList();
        Animal dog1 = new Dog("navn1", "breed1", "/images/animalTest.jpp");
        Animal dog2 = new Dog("navn2", "breed2", "/images/animalTest.jpg");
        Animal dog3 = new Dog("navn3", "breed3", "/images/animalTest.jpg");
        animals.add(dog1);
        animals.add(dog2);
        animals.add(dog3);
        animals.add(dog3);
        animals.add(dog3);
        animals.add(dog3);
        animals.add(dog2);
        animals.add(dog2);
        animals.add(dog2);
        animals.add(dog2);
        animals.add(dog1);
        animals.add(dog1);
        animals.add(dog1);
        animals.add(dog2);
        animals.add(dog2);
        animals.add(dog2);
        animals.add(dog3);
        animals.add(dog3);
        animals.add(dog3);
    }



    public ObservableList<Animal> getAnimals() {
        return animals;
    }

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




