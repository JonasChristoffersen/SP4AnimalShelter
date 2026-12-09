package org.animalshelter;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.HashMap;

public class AnimalShelter {
    private DataParser dataParser;
    private String name;
    private HashMap<String,Employee> employeeHashMap;
    private ObservableList<Animal> animals;
    private ObservableList<Cage> cages;

    public AnimalShelter(DataParser dataParser) {
        this.dataParser = dataParser;
        animals = FXCollections.observableArrayList();
        Animal dog1 = new Dog("navn1", "breed1", "/images/animalTest.jpp");
        Animal dog2 = new Dog("navn2", "breed2", "/images/animalTest.jpg");
        Animal dog3 = new Dog("navn3", "breed3", "/images/animalTest.jpg");
        employeeHashMap = dataParser.makeEmployeeMap();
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

        cages = FXCollections.observableArrayList();
        Cage cage1 = new Cage("Large", "Outdoor");
        Cage cage2 = new Cage("Large", "Indoor");
        Cage cage3 = new Cage("Small", "Outdoor");
        Cage cage4 = new Cage("Medium", "Indoor");
        cages.add(cage3);
        cages.add(cage1);
        cages.add(cage2);
        cages.add(cage1);
        cages.add(cage3);
        cages.add(cage4);
        cages.add(cage4);
        cages.add(cage1);
        cages.add(cage3);
        cages.add(cage2);
        cages.add(cage1);
        cages.add(cage2);
        cages.add(cage4);
        cages.add(cage4);
        cages.add(cage3);
    }

    public ObservableList<Animal> getAnimals() {
        return animals;
    }

    public ObservableList<Cage> getCages() {
        return cages;
    }

    public HashMap<String, Employee> getEmployeeHashMap() {
        return employeeHashMap;
    }
}




