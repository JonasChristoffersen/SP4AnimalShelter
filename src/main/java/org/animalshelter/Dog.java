package org.animalshelter;

import java.time.LocalDate;

public class Dog extends Animal {
    private int activityLevel;
    private String size;

    public Dog(String name, String breed, String imagePath) {
        super(name, breed, imagePath);
    }

    public Dog(String name, int age, LocalDate checkIn, double weight, Boolean isChildFriendly, String breed, String species, int animal_id) {
        super(name,breed,age, isChildFriendly,weight,checkIn, species, animal_id);
    }

}

