package org.animalshelter;

import java.time.LocalDate;

public class Dog extends Animal {
    private int activityLevel;
    private String size;

    public Dog(String breed, String imagePath, String description) {
        super(breed, imagePath, description);
    }

    public Dog(String name, int age, LocalDate checkIn, double weight, Boolean isChildFriendly, String breed,
               String species, int animal_id, String imagePath, String description) {
        super(name,breed,age, isChildFriendly,weight,checkIn, species, animal_id, imagePath, description);
    }

}

