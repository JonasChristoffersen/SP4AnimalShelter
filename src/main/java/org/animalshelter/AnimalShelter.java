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
    private ObservableList<Animal> availableAnimals;
    private HashMap<String, Animal> breedMap;

    public AnimalShelter(HashMap<String, Employee> employeeHashMap, ArrayList<Animal> animals, HashMap<Integer, Cage> cageHashMap, HashMap<String, Animal> breedMap) {
        this.animals = FXCollections.observableArrayList();
        this.employeeHashMap = employeeHashMap;
        this.animals.addAll(animals);
        this.cageHashMap = cageHashMap;
        this.availableAnimals = findAvailableAnimals();
        this.breedMap = breedMap;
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


    public ObservableList<Animal> findAvailableAnimals() {
        availableAnimals = FXCollections.observableArrayList(animals);
        for (Animal animal : animals) {
            for (Cage cage : cageHashMap.values()) {
                if (cage.getOccupiedBy() == animal) {
                    availableAnimals.remove(animal);
                }
            }
        }
        return availableAnimals;
    }

    public ObservableList<Animal> getAvailableAnimals() {
        return availableAnimals;
    }



    public HashMap<String, Animal> getBreedMap() {
        return breedMap;
    }
}




