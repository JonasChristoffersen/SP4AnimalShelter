package org.animalshelter;

import java.time.LocalDateTime;

public abstract class Animal {
    private String name;
    private int age;
    private LocalDateTime checkIn;
    private int animalID;
    private double weight;
    private boolean isChildFriendly;
    private String breed;
    private String imagePath;
    private static int count = 1;

    public Animal(String name, String breed, String imagePath) {
        this.name = name;
        this.breed = breed;
        this.imagePath = imagePath;
        this.animalID = count;
        count++;
    }

    public String getName() {
        return name;
    }

    public int getAnimalID() {
        return animalID;
    }

    public String getBreed() {
        return breed;
    }

    public String getImagePath() {
        return imagePath;
    }

    @Override
    public String toString() {
        return getName();
    }

}

