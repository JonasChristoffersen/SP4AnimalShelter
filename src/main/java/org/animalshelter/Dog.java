package org.animalshelter;

import java.time.LocalDate;

public class Dog extends Animal {
    private int activityLevel;
    private String size;

    public Dog(String name, String breed, String imagePath) {
        super(name, breed, imagePath);
    }

    public Dog(String name, int age, LocalDate checkIn, double weight, Boolean isChildFreindly, String breed, String species) {
        super(name,breed,age,isChildFreindly,weight,checkIn, species);
    }

}

