package org.animalshelter;

import java.time.LocalDateTime;

public class Cage {
    private String cageSize;
    private String cageType;
    private int cageID = 0;
    private boolean isAvailable;
    private Animal occupiedBy;
    private static int count = 1;


    //cageHashMap.put(cageID, new Cage(cageID,cageSize,cageType,isAvailable));
    public Cage(int cageID, String cageSize, String cageType, Boolean isAvailable) {
        this.cageID = cageID;
        this.cageSize = cageSize;
        this.cageType = cageType;
        this.isAvailable = isAvailable;
    }

    public int getCageID() {
        return cageID;
    }

    public void toggleAvailable() {
        isAvailable = occupiedBy == null;
    }

    public String getCageSize() {
        return cageSize;
    }

    public String getCageType() {
        return cageType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public Animal getOccupiedBy() {
        return occupiedBy;
    }

    public void setOccupiedBy(Animal occupiedBy) {
        this.occupiedBy = occupiedBy;
        toggleAvailable();
    }
}
