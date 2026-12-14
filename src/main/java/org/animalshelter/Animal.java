package org.animalshelter;

import javafx.scene.image.Image;

import java.time.LocalDate;

public abstract class Animal {
    private String name;
    private int age;
    private LocalDate checkIn;
    private int animalID;
    private double weight;
    private boolean isChildFriendly;
    private String breed;
    private String species;
    private String imagePath;
    private Image image;
    private String description;
    private static int count = 1;

    public Animal(String breed, String imagePath, String description) {
        this.breed = breed;
        this.imagePath = imagePath;
        this.description = description;

    }

    //Used for creating animal
    public Animal(String name, String breed, int age, boolean isChildFriendly, double weight, LocalDate checkIn, String species, int animalID, String imagePath, String description) {
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.isChildFriendly = isChildFriendly;
        this.weight = weight;
        this.checkIn = checkIn;
        this.species = species;
        this.animalID = animalID;
        this.imagePath = imagePath;
        if (imagePath != null) {
            this.image = new Image(imagePath);
        }
        this.description = description;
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
        return name + " (" +animalID + ")";
    }

    public String getSpecies() {
        return species;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public double getWeight() {
        return weight;
    }

    public int getAge() {
        return age;
    }

    public boolean getIsChildFriendly() {
        return isChildFriendly;
    }

    public String getDescription() {
        return description;
    }

    public Image getImage() {
        return image;
    }
}

