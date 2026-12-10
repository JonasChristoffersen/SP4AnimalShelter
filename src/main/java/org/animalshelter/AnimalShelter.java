package org.animalshelter;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AnimalShelter {
    private String name;
    private HashMap<String,Employee> employeeHashMap;
    private HashMap<Integer, Cage> cageHashMap;
    private ObservableList<Animal> animals;
    private ObservableList<Cage> cages;

    public AnimalShelter(HashMap<String, Employee> employeeHashMap, ArrayList<Animal> animals, HashMap<Integer, Cage> cageHashMap) {
        this.animals = FXCollections.observableArrayList();
        this.employeeHashMap = employeeHashMap;
        this.animals.addAll(animals);
        this.cageHashMap = cageHashMap;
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

    public Map<Integer, Cage> getCageHashMap() {
        return cageHashMap;
    }



}




