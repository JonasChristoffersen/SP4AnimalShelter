package org.animalshelter;

public class Cage {
    private String cageSize;
    private String cageType;
    private int cageID;
    private boolean isAvailable;
    private Animal occupiedBy;

    public Cage(int cageID, String cageSize, String cageType, Boolean isAvailable, Animal occupiedBy) {
        this.cageID = cageID;
        this.cageSize = cageSize;
        this.cageType = cageType;
        this.isAvailable = isAvailable;
        this.occupiedBy = occupiedBy;
    }

    public int getCageID() {
        return cageID;
    }

    public String getCageType() {
        return cageType;
    }

    public String getCageSize() {
        return cageSize;
    }

    public void toggleAvailable() {
        isAvailable = occupiedBy == null;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public Animal getOccupiedBy() {
        return occupiedBy;
    }

    public void setOccupiedBy(Animal occupiedBy) {
        this.occupiedBy = occupiedBy;
        toggleAvailable();
    }

    @Override
    public String toString() {
        return "(" + cageID + ") " + cageSize;
    }
}