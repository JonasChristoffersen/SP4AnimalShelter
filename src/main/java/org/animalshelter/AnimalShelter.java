package org.animalshelter;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.animalshelter.controllers.FosterFamilyProfileController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AnimalShelter {
    private HashMap<String,Employee> employeeHashMap;
    private HashMap<Integer, Cage> cageHashMap;
    private ObservableList<Animal> animals;
    private ObservableList<Animal> uncagedAnimals;
    private ObservableList<Animal> upForAdoptionAnimals;
    private HashMap<String, Animal> breedMap;
    private HashMap<Integer, FosterFamily> fosterFamilyMap;
    private HashMap<Animal, ArrayList<JournalEntry>> entryMap;

    public AnimalShelter(HashMap<String, Employee> employeeHashMap,
                         ArrayList<Animal> animals,
                         HashMap<Integer, Cage> cageHashMap,
                         HashMap<String, Animal> breedMap,
                         HashMap<Integer, FosterFamily> fosterFamilyMap
    ) {
        this.animals = FXCollections.observableArrayList();
        this.employeeHashMap = employeeHashMap;
        this.animals.addAll(animals);
        this.cageHashMap = cageHashMap;
        this.fosterFamilyMap = fosterFamilyMap;
        this.uncagedAnimals = findUncagedAnimals();
        this.upForAdoptionAnimals = findUpForAdoptionAnimals();
        this.breedMap = breedMap;
        this.entryMap = new HashMap<>();
    }

    public ObservableList<Animal> getAnimals() {
        return animals;
    }

    public HashMap<String, Employee> getEmployeeHashMap() {
        return employeeHashMap;
    }

    public Map<Integer, Cage> getCageHashMap() {
        return cageHashMap;
    }

    public Map<Integer, FosterFamily> getFosterFamilyMap() {
        return fosterFamilyMap;
    }

    private ObservableList<Animal> findUncagedAnimals() {
        uncagedAnimals = FXCollections.observableArrayList(animals);
        for (Animal animal : animals) {
            for (Cage cage : cageHashMap.values()) {
                if (cage.getOccupiedBy() == animal) {
                    uncagedAnimals.remove(animal);
                    break;
                }
            }
        }
        return uncagedAnimals;
    }

    public ObservableList<Animal> getUncagedAnimals() {
        return uncagedAnimals;
    }

    private ObservableList<Animal> findUpForAdoptionAnimals() {
        upForAdoptionAnimals =  FXCollections.observableArrayList(animals);
        for (Animal animal : animals) {
            for (FosterFamily fosterFamily : fosterFamilyMap.values()) {
                if (fosterFamily.getAnimalInCare() == animal) {
                    upForAdoptionAnimals.remove(animal);
                    break;
                }
            }
        }
        return upForAdoptionAnimals;
    }

    public ObservableList<Animal> getUpForAdoptionAnimals() {
        return upForAdoptionAnimals;
    }

    public HashMap<String, Animal> getBreedMap() {
        return breedMap;
    }

    public void addToAnimalList(Animal animal) {
        animals.add(animal);
        uncagedAnimals.add(animal);
        upForAdoptionAnimals.add(animal);
    }

    public void addFosterFamilyToList(int family_id, FosterFamily fosterFamily) {
        getFosterFamilyMap().put(family_id, fosterFamily);
    }

    public HashMap<Animal, ArrayList<JournalEntry>> getEntryMap() {
        return entryMap;
    }
}