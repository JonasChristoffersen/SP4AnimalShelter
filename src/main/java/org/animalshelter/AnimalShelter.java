package org.animalshelter;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;

public class AnimalShelter {
    private String name;
    //private ArrayList<Animal> animals;
    private ObservableList<Animal> animals;
    private ArrayList<Employee> employees;
    private ArrayList<Cage> cages;
    private Employee currentUser;

    public AnimalShelter() {
        animals = FXCollections.observableArrayList();
        animals.add(new Dog("navn1", "breed1", "images/animalTest.png"));
        animals.add(new Dog("navn2", "breed2", "images/animalTest.png"));
        animals.add(new Dog("navn3", "breed3", "images/animalTest.png"));
    }



    public ObservableList<Animal> getAnimals() {
        return animals;
    }

}
