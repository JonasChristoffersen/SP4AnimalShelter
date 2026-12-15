package org.animalshelter;

public class FosterFamily {
    private int familyID;
    private String name;
    private String address;
    private boolean hasChildren;
    private boolean hasAnimal;
    private Animal animalInCare;


    public FosterFamily(int familyID, String name, String address, boolean hasChildren, boolean hasAnimal, Animal animalInCare) {
        this.familyID = familyID;
        this.name = name;
        this.address = address;
        this.hasChildren = hasChildren;
        this.hasAnimal = hasAnimal;
        this.animalInCare = animalInCare;
    }

    public int getFamilyID() {
        return familyID;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public boolean getHasChildren() {
        return hasChildren;
    }

    public boolean getHasAnimal() {
        return hasAnimal;
    }

    public void setHasAnimal(boolean hasAnimal) {
        this.hasAnimal = hasAnimal;
    }

    public Animal getAnimalInCare() {
        return animalInCare;
    }

    public void setAnimalInCare(Animal animalInCare) {
        this.animalInCare = animalInCare;
    }
}
